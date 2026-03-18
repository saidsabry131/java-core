package org.example.exampl2;

import java.util.*;

public class Example {
    public static void main(String[] args) {
        /*
          Comparable <x> --> interface --> int compareTo(x o) method
          Comparator <x> --> interface --> int compare(x o1, x o2) method
         */

        Comparator<Dog> comparator= new Comparator<Dog>() {
            @Override
            public int compare(Dog o1, Dog o2) {
                if(o1.getName().compareTo(o2.getName()) != 0) {
                    return o1.getName().compareTo(o2.getName());
                }
                return o1.getAge()- o2.getAge() ;
            }
        };
        Comparator<Dog> c2 =(d1,d2)-> d1.getName().compareTo(d2.getName());
        Set<Dog> dogs = new LinkedHashSet<>();
        dogs.add(new Dog(5, "a"));
        dogs.add(new Dog(3, "b"));
        dogs.add(new Dog(7, "c"));
        dogs.add(new Dog(5, "d"));
        dogs.add(new Dog(5, "a"));
        dogs.add(new Dog(1,"f"));
        

        for (Dog dog : dogs) {
            System.out.println(dog);
        }
    }
}
