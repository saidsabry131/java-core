package org.example.example2;

public class Example2 {
    public static void main(String[] args) {

        OddNumberThread task =new OddNumberThread();
        Thread oddThread = new Thread(task,"thread-odd-name");
        Thread oddThread2 = new Thread(task,"thread-odd-name-2");
        oddThread2.start();
        oddThread.start();
    }
}
