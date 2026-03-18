package org.example.Callable_example;

import java.util.concurrent.*;

public class Example10 {
    public static void main(String[] args) {
        int n = Runtime.getRuntime().availableProcessors();
        ExecutorService ex= Executors.newFixedThreadPool(n);

        Runnable r = ()->{
            System.out.println("Hello from thread: " + Thread.currentThread().getName());
        };
        Callable<?> c = ()->{
            Thread.sleep(10000);
            System.out.println("Hello from callable thread: " + Thread.currentThread().getName());
            return "Callable Result";
        };

       Future<?>future = ex.submit(c);
       // do something else 
        try {
            System.out.println(future.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        ex.shutdown();


    }
}
