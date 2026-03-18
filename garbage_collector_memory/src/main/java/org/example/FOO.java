package org.example;

import java.util.concurrent.Semaphore;

public class FOO {
    private final Semaphore semaphore1 = new Semaphore(0);
    private final Semaphore semaphore2 = new Semaphore(0);

    public FOO() {
        // Constructor
    }
    public void printFirst(Runnable printFirst) throws InterruptedException {
        printFirst.run();
        semaphore1.release();

    }
    
}
