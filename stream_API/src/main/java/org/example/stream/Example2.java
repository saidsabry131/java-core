package org.example.stream;

import java.util.Collections;
import java.util.Random;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

public class Example2 {
    public static void main(String[] args) {
        // how create the source
        // collections
//        Collections.emptyList();
//        Stream<Integer> s=Stream.empty();

        Stream<Integer> s1 = Stream.of(1,2,3,4,5,6,7,8,9);

        Supplier<Integer> sp = ()->{
            Random random = new Random();
            return random.nextInt(100);// [0,100[
        };
        Stream<Integer> s2 = Stream.generate(sp); // infinite

//        s2.limit(10) // limit the output
//        .forEach(x-> System.out.println(x));

        UnaryOperator<Integer> u = (x)-> x+1;
        Stream<Integer> s3 = Stream.iterate(1,u);
//        s3.limit(10).forEach(System.out::println); // 1,2,3,4,5,6,7,8 ...

        Stream<Integer> s4 = Stream.iterate(1,x->x<=10, x->x+1);
        s4.forEach(System.out::println);

        UnaryOperator<String> st = (w)-> w.length()+" ";
    }

}
