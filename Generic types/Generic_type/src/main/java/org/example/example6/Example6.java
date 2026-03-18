package org.example.example6;

public class Example6 {
    public static void main(String[] args) {
        B<Integer> b = new B<>();
        b.a="10";

        A<Integer> a = new A<>();
        a.a=10;
        System.out.println(b.a.getClass());
        System.out.println(a.a.getClass());


    }
}
