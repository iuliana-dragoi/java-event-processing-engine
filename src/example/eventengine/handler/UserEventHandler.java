package example.eventengine.handler;

import example.eventengine.annotation.EventHandler;
import example.eventengine.core.Event;
import example.eventengine.model.UserRegisteredEvent;

public class UserEventHandler {

    @EventHandler(UserRegisteredEvent.class)
    public void handleUserRegistration(Event event) {
        System.out.println("Handling user registration: " + event.getEventId());

        System.out.println(
            "User registered: " + event.getPayload().get("email")
        );
    }
}
