package example.eventengine.model;

import example.eventengine.core.Event;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

public class UserRegisteredEvent implements Event {

    private String eventId = UUID.randomUUID().toString();
    private final LocalDateTime timestamp = LocalDateTime.now();
    private final Map<Object, Object> payload;

    public UserRegisteredEvent(Map<Object, Object> payload) {
        this.payload = payload;
    }

    @Override
    public String getEventId() {
        return eventId;
    }

    @Override
    public String getEventType() {
        return getClass().getSimpleName();
    }

    @Override
    public LocalDateTime getTimeStamp() {
        return timestamp;
    }

    @Override
    public Map<Object, Object> getPayload() {
        return payload;
    }
}
