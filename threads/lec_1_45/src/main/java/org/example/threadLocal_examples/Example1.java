package org.example.threadLocal_examples;

public class Example1 {
    // <Integer> type of value that store in thread local
    final static ThreadLocal<Integer> local
            = ThreadLocal.withInitial(()->0); // withInitial() method to set initial value

    public static void main(String[] args) {

        /*
         threadLocal has map
         {
         t1 => value1 ,
          t2 => value2 ,
           t3 => value3
           }



         the most important method
         1- set() : threadLocal take the current thread to hash  to set value in thread local
         2- get() : threadLocal take the current thread to hash  to get value from thread local
         3- remove() : to remove the value from thread local
         */
        Runnable r1 = ()->{
            while (true){

                try {
                    local.set(10);
                    Thread.sleep(2000);
                    System.out.println("value in thread  : " + Thread.currentThread().getName() +" : "+local.get());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Runnable r2 = ()->{
            while (true){

                try {
                    local.set(20);
                    Thread.sleep(2000);
                    System.out.println("value in thread  : " + Thread.currentThread().getName() +" : "+local.get());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        Thread t1 = new Thread(r1, "t1");
        Thread t2 = new Thread(r2, "t2");
        t1.start();
        t2.start();
    }
}
