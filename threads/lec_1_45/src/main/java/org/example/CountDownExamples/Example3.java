package org.example.CountDownExamples;

import java.util.concurrent.Semaphore;

public class Example3 {
   static Semaphore s = new Semaphore(1);
    public static void main(String[] args) {
        demo();
    }

     static void demo() {
         try { // not throw StackOverFlow Exception but when permits are 0 it will wait forever (deadlock)
             s.acquire();
             System.out.println(":)");
             demo();
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }finally {
             s.release();
         }
     }
}
