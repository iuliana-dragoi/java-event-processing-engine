package example.eventengine.engine;

import example.eventengine.core.Event;
import example.eventengine.util.HandlerMetadata;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventEngine {

    private final List<HandlerMetadata> handlers;
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public EventEngine(List<HandlerMetadata> handlers) {
        this.handlers = handlers;
    }

    public ExecutorService getExecutor() {
        return executor;
    }

    public void publish(Event event) {

        List<HandlerMetadata> matchingHandlers = handlers.stream()
                .filter(h -> h.eventType().isAssignableFrom(event.getClass()))
                .toList();

        for (HandlerMetadata handler : matchingHandlers) {
            try {
                System.out.println("\nInvoking: " + handler.method().getName());
                handler.method().invoke(handler.handlerInstance(), event);
            } catch (Exception e) {
                System.err.println("Error invoking handler: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
