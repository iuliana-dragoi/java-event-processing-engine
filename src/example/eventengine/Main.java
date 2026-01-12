package example.eventengine;

import example.eventengine.core.EventContext;
import example.eventengine.engine.EventEngine;
import example.eventengine.handler.UserEventHandler;
import example.eventengine.model.UserRegisteredEvent;
import example.eventengine.util.EventScanner;
import example.eventengine.util.HandlerMetadata;

import java.util.List;
import java.util.Map;

public class Main {

    static void main() {

        UserEventHandler handler = new UserEventHandler();
        List<HandlerMetadata> metadata = EventScanner.scan(handler);

        EventEngine engine = new EventEngine(metadata);
        UserRegisteredEvent event = new UserRegisteredEvent(Map.of("email", "test@test.com"));
        engine.publish(new EventContext(event, Map.of()));
    }
}
