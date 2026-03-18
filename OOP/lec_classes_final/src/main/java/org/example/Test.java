package org.example;

public interface Test {
     int x=100;
    static void getX(){
        System.out.println("X is: " + x);
    };

    default void printX() {
        System.out.println("X is: " + x);
    }
}
