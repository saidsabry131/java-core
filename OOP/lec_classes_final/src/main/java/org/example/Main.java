package org.example;

public class Main {
    public static void main(String[] args) {

//        final int x;
//        x=100;
//
//        System.out.println(changeX(x)); //101
//        System.out.println(x);// 100

        Test cat = new Cat();
        cat.printX();
        Test.getX();
//        System.out.println(cat.name);
        Cat cat2 = new Cat();
        System.out.println(cat2.name);
    }
    public static int changeX(final int x) {

       // x=100; // error
        return x+1;
    }
}