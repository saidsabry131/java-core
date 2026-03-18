package org.example.Sets_Examples;

import java.util.*;
import java.util.stream.Collectors;

public class Example1 {
    public static void main(String[] args) {
        Set<Integer> set1 = Set.of(1, 2, 3, 4, 5);
        Set<Integer> set2 = new HashSet<>();
        Set<Integer> set3 = new LinkedHashSet<>();
        Set<Integer> set4 = new TreeSet<>();
        Set<Integer> set5 = Arrays.asList(1, 2, 3, 4, 5).stream().collect(Collectors.toSet()); // can add and remove elements

        set5.add(6);
        //set5.remove(new Integer(2));
        System.out.println(set5);
    }
}
