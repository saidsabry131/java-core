package org.example.example3;

public class DBRunnable1 implements Runnable {
    @Override
    public void run() {
        try {
            Thread.sleep(3000);
            System.out.println("DBRunnable1 is ending");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
