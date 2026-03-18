package org.example.concurrent_collections_example;

import java.util.Deque;
import java.util.HashMap;
import java.util.NavigableSet;
import java.util.concurrent.*;

public class Example1 {
    public static void main(String[] args) {
        ConcurrentMap<Integer,String> m1
                = new ConcurrentHashMap<>(); // eq hashMap not sorted

        ConcurrentSkipListMap<Object, Object> m2
                = new ConcurrentSkipListMap<>();// eq treeMap sorted

         ConcurrentNavigableMap<?,?> m3
        = new ConcurrentSkipListMap<>();// eq treeMap sorted

        NavigableSet<Integer> s1 =
                new ConcurrentSkipListSet<>(); // TreeSet / sorted

        ConcurrentLinkedQueue<?> q1
                = new ConcurrentLinkedQueue<>(); // eq LinkedList FIFO // order  and not sorted
        Deque<?> d
                = new ConcurrentLinkedDeque<>(); // eq queue + stack // order && not sorted

        CopyOnWriteArrayList<?> list
                = new CopyOnWriteArrayList<>(); // eq ArrayList not sorted

        CopyOnWriteArraySet<?> set
                = new CopyOnWriteArraySet<>(); // eq HashSet not sorted
        System.out.println(m1.keySet());

    }
}
