package org.example.CountDownExamples;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class Example4 {
   static ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    public static void main(String[] args) {
        demo();
    }

     static void demo() {
         try { // this will throw StackOverFlow Exception
             lock.writeLock().lock();
             System.out.println(":) " + Thread.currentThread().getName());
             demo();
         } catch (Exception e) {
             throw new RuntimeException(e);
         }finally {
             lock.writeLock().unlock();
         }
     }
}
