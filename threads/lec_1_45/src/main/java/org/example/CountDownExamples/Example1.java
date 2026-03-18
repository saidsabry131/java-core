package org.example.CountDownExamples;

import java.time.LocalDateTime;
import java.util.concurrent.*;

public class Example1 {
    public static void main(String[] args) {
//        CyclicBarrier c = new CyclicBarrier(3);
//
//        Runnable r = ()->{
//            try {
//                c.await();
//                System.out.println(":)");
//            } catch (Exception e) {
//                System.out.println("exception :(");
//            }
//
//        };
//
//        ExecutorService ex = Executors.newFixedThreadPool(3) ;
//        ex.submit(r);
//        ex.submit(r);
////        ex.submit(r);
//        ex.shutdown();

        CountDownLatch count = new CountDownLatch(3);

        Runnable r = ()->{
            try {

                count.countDown();
                count.await();
                System.out.println(":) " + LocalDateTime.now() + " : " + count.getCount());
            } catch (InterruptedException e) {
                System.out.println("exception :(");
            }


        };

        ExecutorService ex = Executors.newFixedThreadPool(3);
        ex.submit(r);
        ex.submit(r);
        ex.submit(r);

        ex.shutdown();
    }
}
