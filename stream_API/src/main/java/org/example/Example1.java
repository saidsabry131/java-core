package org.example;

import java.util.List;
import java.util.function.Predicate;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(1,2,45,4,6,8,0,3,33,99);
        for (int i: ls)
        {
            if (i%2==0)
                System.out.print(i + " ");
        }


        ls.stream()
                .filter(x->x%2==0)
                .forEach(x-> System.out.print(x));
    }
}
