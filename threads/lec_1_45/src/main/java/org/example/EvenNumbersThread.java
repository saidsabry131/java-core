package org.example;

public class EvenNumbersThread extends Thread {

    @Override
    public void run()
    {
        for (int i = 0; i <= 10; i++) {
            if( i % 2 != 0) {
                continue;
            }
            System.out.println("Even number: " + i + " in thread: " + Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}