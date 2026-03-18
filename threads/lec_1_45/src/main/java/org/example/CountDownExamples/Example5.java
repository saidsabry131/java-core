package org.example.CountDownExamples;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

public class Example5 {

    static ThreadLocal<Integer> threadLocal = ThreadLocal.withInitial(()->0);
    static AtomicInteger counter = new AtomicInteger(0);

    public  static void main(String[] args) throws InterruptedException {
        // AtomicInteger is used to ensure thread-safe operations on the counter
        // AtomicBoolean
        // AtomicLong
        // AtomicReference

//        AtomicInteger counter = new AtomicInteger(0);
//        int res = counter.addAndGet(100);
//        System.out.println(res);

        Runnable r = ()->{
            threadLocal.set(threadLocal.get()+1);
            System.out.println("Thread: " + Thread.currentThread().getName() + " Counter: " + threadLocal.get());
        };
        ExecutorService es = Executors.newFixedThreadPool(5);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);
        es.submit(r);

        es.shutdown();

        System.out.println("Final Counter: " + counter.get());
    }
}
