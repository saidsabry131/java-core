package org.example.execute_service;

import java.util.Comparator;
import java.util.TreeSet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Example9 {
    public static void main(String[] args) {
        // submit()
        int n = Runtime.getRuntime().availableProcessors();
        ExecutorService ex= Executors.newFixedThreadPool(n);
        Runnable r1 = () -> {
            System.out.println("Thread name: " + Thread.currentThread().getName());
        };
        Future<?> future=ex.submit(r1,"Task completed");
        try {
            System.out.println(" the results from thread : "+future.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        ex.shutdown();

    }
}
