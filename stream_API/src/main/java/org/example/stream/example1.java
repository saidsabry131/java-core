package org.example.stream;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class example1 {
    public static void main(String[] args) {
        List<Integer> ls = List.of(2,4,5,6,8);

        Predicate<Integer> p = (x)-> x%2==1;
//        Function<Integer,Boolean> f = (x)->x%2==0;
        Consumer<Integer> c = (x)-> System.out.println(x);
        Consumer<Integer> cs = System.out::println;

        ls.stream()
                .filter(p)
                .forEach(cs);



    }
}
