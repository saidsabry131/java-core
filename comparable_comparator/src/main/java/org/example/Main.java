package org.example;

import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

        Set<Cat> cats = new TreeSet<>();
        cats.add(new Cat(4)); // not able to compare which Cat is greater than which one
        cats.add(new Cat(3));
        cats.add(new Cat(2));
        cats.add(new Cat(5));
        cats.add(new Cat(100));

        // Treeset not able to compare instances of Cat class

//        System.out.println(cats); // throws ClassCastException because Cat does not implement Comparable
        cats.forEach(System.out::println); // throws ClassCastException because Cat does not implement Comparable

    }
}