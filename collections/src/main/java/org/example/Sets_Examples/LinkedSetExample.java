package org.example.Sets_Examples;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedSetExample {
    public static void main(String[] args) {
        Set<Integer> set1 = new LinkedHashSet<>(2); // ordered set
        set1.add(10000);
        set1.add(-10000);
        set1.add(2);
        set1.add(100);
        set1.add(200);
        set1.add(600);
        set1.add(100);
        System.out.println(set1);
    }
}
