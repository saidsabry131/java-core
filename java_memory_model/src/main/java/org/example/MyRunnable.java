package org.example;

public class MyRunnable implements Runnable{
    final Object lock = new Object();
    private  int count = 0;
    @Override
    public void run() {
        for (int i = 0; i < 20; i++) {
           synchronized (lock){
                this.count++;
            }
        }
        System.out.println(Thread.currentThread().getName()+" count: "+this.count);
    }
}
