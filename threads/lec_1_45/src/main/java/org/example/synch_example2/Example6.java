package org.example.synch_example2;

public class Example6 {
    public static void main(String[] args) {
        A a = new A(); // this is the monitor object
        A b = new A(); // this is another monitor object
        Thread t1 = new Thread("T1") {
            @Override
            public void run() {
                a.m2();
            }
        };

        Thread t2 = new Thread("T2") {
            @Override
            public void run() {
                a.m2();
            }
        };

        t1.start();
        t2.start();
    }
}
