package org.example.example3;

public class DBRunnable2 implements Runnable{
    @Override
    public void run() {
        try {
            Thread.sleep(2000);
            System.out.println("DBRunnable2 is ending");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
