package org.example.functions;

import java.util.function.BinaryOperator;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public class Example8 {
    public static void main(String[] args) {
        BinaryOperator<Integer> b = (i,j)->i*j;

        int res = b.apply(10,200);
        System.out.println(res);


    }
}
