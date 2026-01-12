package example.eventengine.handler;

import example.eventengine.model.UserRegisteredEvent;

public interface UserEventHandler {
    void onUserRegistered(UserRegisteredEvent event);
    void onUserRegisteredWithRetry(UserRegisteredEvent event);
}
