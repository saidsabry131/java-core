package org.example.functions;

import java.util.function.BiFunction;
import java.util.function.Function;

public class Example4 {
    public static void main(String[] args) {
        Function<String , Integer> f =(s) -> s.length();
        System.out.println(f.apply("hello")); // length of string

        BiFunction<Integer , Integer ,String> bi =(in1 , in2 )-> in1+" " +in2 + " the return ";

        System.out.println(bi.apply(20, 100));
    }
}
