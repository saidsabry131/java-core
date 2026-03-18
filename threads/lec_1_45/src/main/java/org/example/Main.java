package org.example;

public class Main {
    public static void main(String[] args) {

        EvenNumbersThread evenNumbersThread = new EvenNumbersThread();
//        evenNumbersThread.run();// This will not start a new thread, it will run in the main thread
        evenNumbersThread.start();;

        System.out.println("end" +Thread.currentThread().getName());
        //possibility of output:
        // end 0 2 4 6 8 10 // the most probable output //because evenNumbersThread take some time to start
        // 0 2 4 6 8 10 end
        // 0 end 2 4 6 8 10
    }
}