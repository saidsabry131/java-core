package org.example.stream;

import java.util.List;
import java.util.stream.Stream;

public class Example3 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(121,21,41,81,661);

        boolean xx= ls.stream().allMatch(x->x%2==0);
        boolean xx1= ls.stream().anyMatch(x->x%2==0);
        boolean xx2= ls.stream().noneMatch(x->x%2==0);// shouldnt match the condition

        System.out.println(xx2);
        Stream.iterate(1, x->x+1 ).anyMatch(x->x==10);
    }
}
