package org.example.CountDownExamples;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Example2 {
    public static void main(String[] args) {
        CountDownLatch c = new CountDownLatch(3);
        // you can make another task countdown
        Runnable r = ()->{
            try {

                c.await();
                System.out.println(":) " + LocalDateTime.now());
            } catch (InterruptedException e) {
                System.out.println("exception :(");
            }


        };

        Runnable q = ()->{
            try {
                Thread.sleep(2000);
                c.countDown();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        };

        System.out.println("   "+LocalDateTime.now());
        ExecutorService ex = Executors.newFixedThreadPool(4);
        ex.submit(r);
        ex.submit(r);
        ex.submit(r);



        ex.submit(q);
        ex.submit(q);
        ex.submit(q);

        ex.shutdown();







    }
}
