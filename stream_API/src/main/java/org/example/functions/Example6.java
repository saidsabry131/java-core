package org.example.functions;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class Example6 {
    public static void main(String[] args) {
        Predicate<Integer> p = x -> x%2==0;
        System.out.println(p.test(121)); // false

        BiPredicate<String ,Integer> p2 = (s,n)->s.length()==n;

        boolean b1 = p2.test("HELLO", 5); // true
        boolean b2 = p2.test("HELLO", 7); // false

        System.out.println(b1);
        System.out.println(b2);
    }
}
