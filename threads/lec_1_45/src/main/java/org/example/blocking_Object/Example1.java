package org.example.blocking_Object;

import java.util.concurrent.Semaphore;

public class Example1 {
    int nuOfThread = 4;
    private Semaphore semaphore = new Semaphore(nuOfThread);
    // allow 4 threads to be active in specific block of code

    public static void main(String[] args) {

    }
    void m()
    {
        // t1 , t2
        synchronized (this)
        {
            // t1
        }
    }
    void n()
    {
        // t3
        synchronized (this)
        {
            // not able to enter because t1 entered
        }
    }

    // what if i want to more thread enter
    // use semaphores

    void mm()  {
        // block of code
        // t1 ,t2 ,t3 ,t4 , t5

        try {
            semaphore.acquire();
            // t1 ,t2 ,t3 ,t4
            // t5 can enter after one thread call release() 
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }finally {
            semaphore.release();
        }



    }
}
