package org.example.functions;

import java.util.function.UnaryOperator;

public class Example7 {
    public static void main(String[] args) {
        UnaryOperator<Integer> u = n -> n*100;
       int res =  u.apply(20);

        System.out.println(res);

        UnaryOperator<String> u2 = s-> new StringBuilder(s)
                .reverse().toString();

        String res2 = u2.apply("Hello"); // olleh;

        System.out.println(res2);
    }
}
