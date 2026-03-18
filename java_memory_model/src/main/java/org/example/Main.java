package org.example;

public class Main {
    public static void main(String[] args) {
        Runnable r = new MyRunnable();
        Runnable r2 = new MyRunnable();

        Thread t1 = new Thread(r, "Thread-1");
        Thread t2 = new Thread(r, "Thread-2");
        t1.start();
        t2.start();
    }
}