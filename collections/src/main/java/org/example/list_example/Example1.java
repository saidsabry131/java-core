package org.example.list_example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        // Example of different ways to create lists
        List<String> list = Arrays.asList("apple", "banana", "cherry","apple"); // Immutable list,fixed size
        List<String> list1 =List.of("apple", "banana", "cherry");

        List<String> list2 = new ArrayList<>();
        list2.add("apple");
        list2.add("banana");
        list2.add("cherry");

        Collection<String> list3 = Arrays.asList("apple", "banana", "cherry");

        System.out.println("List 1: " + list);
        System.out.println("List 2: " + list1);
        System.out.println("List 3: " + list2);
        System.out.println("List 4: " + list3);

        String[] a1= {"apple", "banana", "cherry"};
        System.out.println(a1);
    }
}
