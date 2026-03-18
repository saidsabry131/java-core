package org.example.Sets_Examples;

import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        Set<Integer> set1 = new TreeSet<>(); // sorted set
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
