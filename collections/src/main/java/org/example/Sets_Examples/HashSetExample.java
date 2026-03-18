package org.example.Sets_Examples;

import java.util.HashSet;
import java.util.Set;

public class HashSetExample {
    public static void main(String[] args) {
//        Set<Integer> set1 = Set.of(1, 2,5 , 3, 4, 5);// throws exception if duplicate elements are added
        Set<Integer> set2 = new HashSet<>();// if added duplicate elements, it will not throw an exception, but will ignore the duplicates
        // use hashcode and equals method to check for duplicates
        set2.add(10000);
        set2.add(-10000);
        set2.add(2);
//        set2.add(6);
        set2.add(100);
        set2.add(200);
        set2.add(600);
        set2.add(6); // Adding a duplicate element, which will not change the set
        System.out.println(set2);// Output: [1, 2, 3, 4, 5, 6]
        set2.forEach(x-> System.out.print(x + " "));
    }
}
