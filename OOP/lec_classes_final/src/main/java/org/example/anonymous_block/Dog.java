package org.example.anonymous_block;

public class Dog {
    final static String name ;
    final String test;
// order 4
    public Dog()
    {
        System.out.println("dog is created");
    }

//    order 3
    {
        test = "test";
        System.out.println("dog is initialized");
    }

    // order 1
    // the first executed block is the static block
     static {
        name = "dog";
        System.out.println("dog the static block is executed : ");
    }

    // order 2
    static {

        System.out.println("dog the static block is executed again");
    }
    {
        System.out.println("last block");
    }

    static void sayMeow() {
        System.out.println("dog says meow");
    }
}
