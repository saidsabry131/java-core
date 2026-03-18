package org.example.blocking_Object;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Example2 {

    int n ;

    ReadWriteLock lock = new ReentrantReadWriteLock();

    public Example2() {
        this.n = 0;
    }

    // the performance of synchronized method is low
    // because it block the entire object for every thread
    // so if one thread is executing the synchronized method
    // other threads have to wait even if they want to execute
//    public synchronized   void increment(){
//        n++;
//    }
//
//    public synchronized   int getN() {
//        return n;
//    }

    // to improve use lock on specific method
    public void increment(){
        lock.writeLock().lock();
        n++;
        lock.writeLock().unlock();
    }

    public int getN() {
        lock.readLock().lock();
        return n;
    }
}
