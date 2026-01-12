package example.eventengine.util;

import java.lang.reflect.Method;

public record HandlerMetadata(Object handlerInstance, Method method, Class<?> eventType) { }
