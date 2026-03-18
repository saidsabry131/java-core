package org.example.list_example.Linked_List;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        Integer [] integers = new Integer[10];
        integers[2] =100;

        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new LinkedList<>();

        list1.add(10);
        list2.add(10);

        System.out.println("array list : "+list1);
        System.out.println("linked list : "+list2);
        System.out.println(Arrays.toString(integers));

    }
}
