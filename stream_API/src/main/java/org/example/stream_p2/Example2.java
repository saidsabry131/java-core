package org.example.stream_p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class Example2 {
    public static void main(String[] args) {
        List<Integer> list = List.of(1,2,3,1,1,4,5,6,7,8,9,10);
        List<Integer> out = new ArrayList<>();

        Consumer<Integer> c = (a) -> System.out.print(a+" ");
        list.stream()
                .filter(x->x%2==0)
                .peek(a->out.add(a))
                .forEach(c);

        System.out.println("\n"+out);

        Predicate<Integer> p = n->n<5;
        Supplier<Integer> sup = ()-> 10 ;
        list.stream()
                .dropWhile(p) // dropWhile vs takeWhile while(condition)
                .forEach(System.out::println);

        var list1 = list.stream()
//                .filter(p)
                .collect(Collectors.toSet());

        System.out.println(list1);
    }
}
