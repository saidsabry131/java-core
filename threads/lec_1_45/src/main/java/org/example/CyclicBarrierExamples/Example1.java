package org.example.CyclicBarrierExamples;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Example1 {

    public static void main(String[] args) throws InterruptedException {
        System.out.println(Runtime.getRuntime().availableProcessors());
        ExecutorService ex = Executors.newFixedThreadPool(10);
        // if number of thread pool less than number of thread cyclicBarrier(parties)
        // the deadlock will occur

        /*
         what happen if i have
         */

        MyTask task = new MyTask();

        ex.submit(task);
        Thread.sleep(1000);
        ex.submit(task);
        Thread.sleep(1000);
        ex.submit(task);
        Thread.sleep(1000);
        ex.submit(task);
        Thread.sleep(1000);
        ex.submit(task);

        ex.shutdown();
    }

}
