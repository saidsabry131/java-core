package org.example.CyclicBarrierExamples;

import java.sql.Time;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class MyTask implements Runnable {
    private CyclicBarrier barrier;

    public MyTask() {
        barrier = new CyclicBarrier(5);
    }

    @Override
    public void run() {
        try {
            barrier.await(20, TimeUnit.SECONDS); // barrier blocks your threads  // Wait for other tasks to reach this point
            System.out.println(":) All tasks are ready to proceed. : "+ LocalDateTime.now());
        } catch (InterruptedException | BrokenBarrierException | TimeoutException e) {
            System.out.println(":( Some tasks did not reach the barrier in time.");
        }
    }
}
