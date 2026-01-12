package example.eventengine.util;

import example.eventengine.annotation.EventHandler;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class EventScanner {

    public static List<HandlerMetadata> scan(Object handler) {
        List<HandlerMetadata> result = new ArrayList<>();

        for(Method method : handler.getClass().getDeclaredMethods()) {
            if(method.isAnnotationPresent(EventHandler.class)) {
                EventHandler annotation = method.getAnnotation(EventHandler.class);
                result.add(new HandlerMetadata(handler, method, annotation.value()));
            }
        }

        return result;
    }
}
