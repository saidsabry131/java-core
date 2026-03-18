package org.example.Test;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MainTest {
    public static void main(String[] args) throws InterruptedException {

        int numCores = Runtime.getRuntime().availableProcessors();
        ScheduledExecutorService schedule = Executors.newScheduledThreadPool(1);

        Runnable r1 = ()-> {
            try {
                Thread.sleep(7000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(":)" + " " + Thread.currentThread().getName() + " " + LocalDateTime.now());
        };
//        schedule.schedule(r1,1, TimeUnit.SECONDS);
//        schedule.schedule(r1,1, TimeUnit.SECONDS);
//        schedule.schedule(r1,1, TimeUnit.SECONDS);

//        schedule.scheduleAtFixedRate(r1,3,5, TimeUnit.SECONDS);
        schedule.scheduleWithFixedDelay(r1,3,5, TimeUnit.SECONDS);

        Thread.sleep(20000);
        schedule.shutdown();

    }
}
