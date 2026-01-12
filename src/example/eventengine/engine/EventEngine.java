package example.eventengine.engine;

import example.eventengine.core.EventContext;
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

    public void publish(EventContext context) {
        handlers.stream()
            .filter(h -> h.eventType().isAssignableFrom(
                context.getEvent().getClass()
            ))
            .forEach(h -> executor.submit(() -> invoke(h, context)));
    }

    public void invoke(HandlerMetadata handlerMetadata, EventContext context) {
        try {
            handlerMetadata.method().invoke(handlerMetadata.handlerInstance(), context.getEvent());
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
