package org.example.example2;

public class OddNumberThread implements Runnable{
    @Override
    public void run() {
        for (int i = 1; i <=10; i+=2) {
            System.out.printf("odd number %d \t %s\n" , i,Thread.currentThread().getName());


        }
    }
}
