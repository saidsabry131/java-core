package org.example.deadlock_example;

public class Example7 {
    private Object lock1 = new Object();
    private Object lock2 = new Object();

    public void m1()
    {
        // t1
        synchronized (lock1){
            synchronized (lock2){ // deadlock can occur here

            }
        }
    }
    public void m2()
    {
        // t2
        synchronized (lock2)
        {
            synchronized (lock1){ // deadlock can occur here

            }
        }
    }
}
