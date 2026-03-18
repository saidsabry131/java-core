package org.example.execute_service;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Example8 {
    public static void main(String[] args) {
        // 1. ExecutorService inherit  Executor
        // the best way the number of threads is equal to the number of cores
        int coreCount = Runtime.getRuntime().availableProcessors();
        System.out.println("coreCount = " + coreCount);
        ExecutorService executorService =
                Executors.newFixedThreadPool(2);
        // tasks
        Runnable r1=() -> {
            System.out.println("Hello from Runnable 1 "+ Thread.currentThread().getName());
        };

        Runnable r2=() -> {

            System.out.println("Hello from Runnable 2 "+ Thread.currentThread().getName());

        };

        Runnable r3=() -> {
            System.out.println("Hello from Runnable 3 "+ Thread.currentThread().getName());
        };
        Runnable r4=() -> {
            System.out.println("Hello from Runnable 4 " + Thread.currentThread().getName());
        } ;

        Runnable r5=() -> {
            System.out.println("Hello from Runnable 5 " + Thread.currentThread().getName());
        } ;




        executorService.execute(r1);
        executorService.execute(r2);
        executorService.execute(r3);
        executorService.execute(r4);
        executorService.execute(r5);


        System.out.println(executorService.shutdownNow().size()); // return the number of tasks that were awaiting execution


    }
}
