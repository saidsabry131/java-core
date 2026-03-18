package org.example.stream_p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> list = List.of(3,2,5,6,8,1,3,25,50,10,200,2,10);

        Comparator<Integer> c = Collections.reverseOrder();
        list.stream()
                .sorted(c)
                .forEach(a-> System.out.print(a+ " "));

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog(18,"D"));
        dogs.add(new Dog(1,"A"));
        dogs.add(new Dog(10,"E"));
        dogs.add(new Dog(2,"B"));
        dogs.add(new Dog(10,"C"));



        Comparator<Dog> comparable = (d1, d2)-> d1.getAge()-d2.getAge();
        dogs.stream()
                .sorted()
                .forEach(System.out::println);

    }
}
