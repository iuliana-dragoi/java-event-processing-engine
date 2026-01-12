package example.eventengine.handler;

import example.eventengine.annotation.Async;
import example.eventengine.annotation.EventHandler;
import example.eventengine.annotation.Retryable;

import example.eventengine.model.UserRegisteredEvent;

public class UserEventHandlerImpl implements UserEventHandler {

    @EventHandler(UserRegisteredEvent.class)
    @Async
    @Override
    public void onUserRegistered(UserRegisteredEvent event) {
        System.out.println("[ASYNC] Thread: " + Thread.currentThread().getName());
        System.out.println("Sending welcome email to: " + event.getPayload().get("email"));

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Email sent for event: " + event.getEventId());
    }

    @EventHandler(UserRegisteredEvent.class)
    @Retryable(attempts = 5)
    @Override
    public void onUserRegisteredWithRetry(UserRegisteredEvent event) {
        System.out.println("[RETRY] Processing: " + event.getPayload().get("email"));

        if (Math.random() > 0.5) {
            throw new RuntimeException("  Simulated database error");
        }

        System.out.println("User persisted successfully!");
    }
}
