package example.eventengine.core;

import java.time.LocalDateTime;
import java.util.Map;

public interface Event {
    String getEventId();
    String getEventType();
    LocalDateTime getTimeStamp();
    Map<Object, Object> getPayload();
}
