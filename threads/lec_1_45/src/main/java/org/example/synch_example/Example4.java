package org.example.synch_example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Example4 {
    public final static List<Integer> bucket = new ArrayList<>();

    public static void main(String[] args) {

        Producer p1 = new Producer("Producer-1");
        Producer p2 = new Producer("Producer-2");
        Consumer c1 = new Consumer("Consumer-1");
        Consumer c2 = new Consumer("Consumer-2");
        p1.start();
        p2.start();
        c1.start();
        c2.start();


    }
}
