package org.example.list_example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(15);
        System.out.println(list.size());//0
        list.add(10);
        list.add(10);
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(1);
        list.add(2);
//        System.out.println(list.size());

        // display the list

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            Integer value = iterator.next();
            System.out.println(value);
        }

        // Using for-each loop
        list.forEach(x-> {
            x=x + 10;
        }); // This will not change the original list, as x is a copy of the value

        list.forEach(e-> System.out.println(e));

       // list.remove(10); // remove by index
        list.remove((Integer) 10); // remove by value
        System.out.println("After removing 10: " + list);


    }
}
