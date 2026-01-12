package example.eventengine;

import example.eventengine.engine.EventEngine;
import example.eventengine.handler.UserEventHandlerImpl;
import example.eventengine.model.UserRegisteredEvent;
import example.eventengine.util.EventScanner;
import example.eventengine.util.HandlerMetadata;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    static void main() throws InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(4);
        UserEventHandlerImpl handler = new UserEventHandlerImpl();
        List<HandlerMetadata> metadata = EventScanner.scan(handler, executorService);

        EventEngine engine = new EventEngine(metadata);
        UserRegisteredEvent event = new UserRegisteredEvent(Map.of("email", "test@test.com"));
        engine.publish(event);

        Thread.sleep(500);

        engine.getExecutor().shutdown();
        engine.getExecutor().awaitTermination(5, TimeUnit.SECONDS);
    }
}
