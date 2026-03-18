package org.example.strem_part2;

import java.util.List;
import java.util.function.*;

public class Example1 {
    public static void main(String[] args) {
        List<Integer> lst = List.of(1,2,3,100,45,6,80);
        List<String> lst2 = List.of("ali","welcome","hello"); // 3 , 7,5

        Consumer<Integer> s = (x)-> System.out.println(x);
        Function<Integer,Integer> f = (in)-> in*5;
        Function<String,String> f2 = (in)->{
            StringBuilder tmp = new StringBuilder(in);
             return tmp.reverse().toString();
        };
        Predicate<Integer> p = (x)-> x%2==0;

        BinaryOperator<Integer> u = (x,y)->x+y;


        var m= lst2.stream()
                        .mapToInt(y->y.length())
                .mapToObj(dd->new Test(dd))
                                .reduce(new Test(100),
                                        (a,b)-> new Test(a.getX()+b.getX())
                                );
        // 100 + 3 = 103
        // 103 + 7 = 110
        // 110 + 5 = 115

        System.out.println("m : " + m);

        lst2.stream()
                .map(f2)
                .forEach(st-> System.out.println(st));
//                .filter(p)
//                .orElse(s);
    }
}
