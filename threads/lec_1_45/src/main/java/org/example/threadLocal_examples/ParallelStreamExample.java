package org.example.threadLocal_examples;

import java.util.List;

public class ParallelStreamExample {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        numbers.stream()
                .parallel() // Enable parallel processing using forkJoin behind the scenes
                .forEach( n -> {
                    System.out.println("Thread: " + Thread.currentThread().getName() + " processing number : " + n);
                } );

        System.out.println("--- Using parallelStream() ---");

        numbers.parallelStream().
                forEach( n -> {
                    System.out.println("Thread: " + Thread.currentThread().getName() + " processing number : " + n);
                } );
    }
}
