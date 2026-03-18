package org.example.example3;

public class Example3 {
    public static void main(String[] args) {

        var db1 = new DBRunnable1();
        var db2 = new DBRunnable2();

        var th1 = new Thread(db1);
        var th2 = new Thread(db2);
        th1.start();
        th2.start();

        th1.setPriority(2);
        th2.setPriority(1);
        try {
            th2.join();
            th1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("processing .....");

    }
}
