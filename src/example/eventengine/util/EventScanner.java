package example.eventengine.util;

import example.eventengine.annotation.EventHandler;
import example.eventengine.handler.HandlerProxy;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;

public class EventScanner {

    public static List<HandlerMetadata> scan(Object handler, ExecutorService executor) {
        List<HandlerMetadata> result = new ArrayList<>();

        Class<?>[] interfaces = handler.getClass().getInterfaces();
        if (interfaces.length == 0) {
            throw new IllegalArgumentException(
                    "Handler must implement at least one interface: " +
                            handler.getClass().getName()
            );
        }

        Object proxyHandler = Proxy.newProxyInstance(
            handler.getClass().getClassLoader(),
            interfaces,
            new HandlerProxy(handler, executor)
        );


        for(Method method : handler.getClass().getDeclaredMethods()) {
            if(method.isAnnotationPresent(EventHandler.class)) {
                EventHandler annotation = method.getAnnotation(EventHandler.class);
                Class<?> eventType = annotation.value();

                System.out.println("Found handler: " + method.getName() +
                        " for event: " + eventType.getSimpleName());

                Method interfaceMethod = findMethodInInterfaces(
                        interfaces,
                        method.getName(),
                        method.getParameterTypes()
                );

                if (interfaceMethod == null) {
                    throw new IllegalStateException(
                            "Method " + method.getName() + " not found in interfaces"
                    );
                }

                result.add(new HandlerMetadata(proxyHandler, interfaceMethod, annotation.value()));
            }
        }

        return result;
    }

    private static Method findMethodInInterfaces(
            Class<?>[] interfaces,
            String methodName,
            Class<?>[] parameterTypes) {

        for (Class<?> iface : interfaces) {
            try {
                return iface.getMethod(methodName, parameterTypes);
            } catch (NoSuchMethodException e) {
                // Continuă cu următoarea interfață
            }
        }
        return null;
    }
}
