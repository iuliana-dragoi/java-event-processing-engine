package example.eventengine.core;

import java.util.Collections;
import java.util.Map;

public class EventContext { // context de executie

    private final Event event;
    private final Map<String, Object> metadata;

    public EventContext(Event event, Map<String, Object> metadata) {
        this.event = event;
        this.metadata = metadata == null ? Collections.emptyMap() : Collections.unmodifiableMap(metadata);
    }

    public Event getEvent() {
        return event;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }
}
