package org.example.deque_example;

import java.util.ArrayDeque;
import java.util.Deque;

public class Example1 {
    public static void main(String[] args) {
        Deque<Integer> deque=new ArrayDeque<>();
        // push == addFirst in deque
        // pop == removeFirst in deque
        // offer == addLast in deque
        deque.push(1);
        deque.push(2);
        deque.push(3);
        deque.push(-1);
        deque.offer(100);
        deque.offer(200);
        deque.offer(2000);
       //int x= deque.pop();
        System.out.println(deque);
    }
}
