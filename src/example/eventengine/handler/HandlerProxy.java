package example.eventengine.handler;

import example.eventengine.annotation.Async;
import example.eventengine.annotation.Retryable;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.concurrent.ExecutorService;

public class HandlerProxy implements InvocationHandler {

    private final Object realHandler;
    private final ExecutorService executor;

    public HandlerProxy(Object realHandler, ExecutorService executor) {
        this.realHandler = realHandler;
        this.executor = executor;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {

        System.out.println("\n[PROXY] Intercepted: " + method.getName());
        System.out.println("[PROXY] Start time: " + System.currentTimeMillis() + " ------------------");

        boolean isAsync = method.isAnnotationPresent(Async.class);
        Retryable retryable = method.getAnnotation(Retryable.class);
        int maxAttempts = (retryable != null) ? retryable.attempts() : 1;

        Runnable task = () -> {
            int attempt = 0;
            Exception lastException = null;

            while (attempt < maxAttempts) {
                attempt++;
                try {
                    if (maxAttempts > 1) {
                        System.out.println(" Attempt " + attempt + "/" + maxAttempts);
                    }

                    method.invoke(realHandler, args);
                    return;

                } catch (Exception e) {
                    lastException = e;
                    System.out.println("Attempt " + attempt + " failed: " + e.getCause().getMessage());

                    if (attempt < maxAttempts) {
                        System.out.println("Retrying in 500ms...");
                        try {
                            Thread.sleep(500);
                        } catch (InterruptedException ie) {
                            Thread.currentThread().interrupt();
                            break;
                        }
                    }
                }
            }

            if (lastException != null) {
                System.err.println("Failed after " + maxAttempts + " attempts!");
            }
        };

        if (isAsync) {
            System.out.println("Running ASYNCHRONOUSLY");
            executor.submit(task);
        } else {
            System.out.println("Running SYNCHRONOUSLY");
            task.run();
        }

        System.out.println("[PROXY] End time: " + System.currentTimeMillis() + " ------------------");

        return null;
    }

    public Object getRealHandler() {
        return realHandler;
    }

    public ExecutorService getExecutor() {
        return executor;
    }
}
