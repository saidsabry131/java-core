package org.example.synch_example2;

public interface B {
    default void m3(){
        synchronized (this)
        {
            System.out.println("m3 start : " + Thread.currentThread().getName());
        }
    };
}
