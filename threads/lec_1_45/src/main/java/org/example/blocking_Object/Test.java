package org.example.blocking_Object;

public class Test {
    public static void main(String[] args) throws InterruptedException {
        Example2 ex = new Example2();

        Runnable task =()->{
            for (int i = 0; i < 20; i++) {
//                System.out.println(Thread.currentThread().getName());
                ex.increment();
            }

        };

        Runnable task2 = ()->{

                System.out.println( Thread.currentThread().getName()+" : count is : " + ex.getN());

        };

        Thread t1 = new Thread(task,"t1");
        Thread t2 = new Thread(task , "t2");

        Thread t3 = new Thread(task2,"t3");
        Thread t4 = new Thread(task2,"t4");

        t1.start();
        t2.start();
        t3.start();
        t4.start();

//        t1.join();
////        t2.join();
//        t3.join();
    }
}
