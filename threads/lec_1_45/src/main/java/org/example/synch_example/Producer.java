package org.example.synch_example;

import org.example.Main;

import java.util.Random;

public class Producer extends Thread{
    public Producer(String name)
    {
        super(name);
    }

    public void run()
    {
        try {
            while (true) {

                synchronized (Example4.bucket) {
                    Random r = new Random();
                    if (Example4.bucket.size() < 100) {

                        int n = r.nextInt(1000);
                        Example4.bucket.add(n);
                        Example4.bucket.notifyAll();
                        System.out.println("Producer " + currentThread().getName() + "  produced: " + n + " to bucket" + "  size : " + Example4.bucket.size());
                    } else {

                        Example4.bucket.wait(); // producer will wait until notified by consumer

                    }

                }

            }
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
