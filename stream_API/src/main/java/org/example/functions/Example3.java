package org.example.functions;

import java.util.function.Supplier;

public class Example3 {
    public static void main(String[] args) {
        Supplier<Integer> s = ()-> 100; // return integer
        System.out.println(s.get());
    }
}
