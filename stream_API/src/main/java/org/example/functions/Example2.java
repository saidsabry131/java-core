package org.example.functions;

import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class Example2 {
    public static void main(String[] args) {

        Consumer<Integer> cs = (x)->{
            System.out.println(x);
        };

        cs.accept(20); // out the x

        BiConsumer<Integer,String > bi = (i,s)->{
            System.out.println(" integer i : "+i + " string s : "+ s);
        };

        bi.accept(20,"welcome"); // out i,s

        List<Integer> ls = List.of(1,2,3,4,5,6);
        Consumer<Integer> c2 = x-> System.out.println(x*2);
        ls.forEach(c2);
        ls.forEach(x-> System.out.println(x*2));
        ls.forEach(System.out::println);

        Map<Integer,String> mp = Map.of(
                10,"ten",
                4,"four",
                3,"three"

        );

        BiConsumer<Integer,String> bi2 = (k,v)->{
            System.out.println(k + " " + v);
        };

        mp.forEach(bi2);

    }
}
