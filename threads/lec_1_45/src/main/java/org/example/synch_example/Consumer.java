package org.example.synch_example;

public class Consumer extends Thread{
    public Consumer(String name)
    {
        super(name);
    }

    public void run()
    {
        try {
            while (true) {
                // synchronized (this){}
                // any object can be used as a monitor for synchronization
                // if use this as monitor, then all threads will synchronize on the class object
                // we will have many monitors
                // any thread out of the class not able to show the synchronized block
                synchronized (Example4.bucket) {// decide which object to synchronize on , which is our monitor
                    if (!Example4.bucket.isEmpty()) {

                        int n = Example4.bucket.get(0);
                        Example4.bucket.remove(0);
                        Example4.bucket.notifyAll();
                        System.out.println("Consumer " + currentThread().getName() + "  consumed: " + n + " from bucket" + " size : " + Example4.bucket.size());
                    } else {
                        Example4.bucket.wait();
                    }
                }
            }
        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
