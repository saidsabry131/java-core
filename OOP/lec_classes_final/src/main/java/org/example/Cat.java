package org.example;

public class Cat implements Test {
      String name;

    Cat() {
        Test.getX();// Calling static method from interface
        printX(); // Calling default method from interface
        Test.super.printX();
    }
    @Override
    public void printX() {
        System.out.println("Cat printX");
    }
    void getX(){
        System.out.println("X is: " + "okgojigjij");
    }



}
