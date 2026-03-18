package org.example.synch_example2;

public class A {
    public void m1()
    {
        synchronized (this)
        {
            System.out.println("m1 start : " + Thread.currentThread().getName());
        }
    }

    public  synchronized void m2()
    {
        System.out.println("m2 start : " + Thread.currentThread().getName());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("m2 end : " + Thread.currentThread().getName());
    }
}
