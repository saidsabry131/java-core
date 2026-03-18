package org.example.example1;

public class Example1 {
    public static void main(String[] args) {
        A a1 = new A();
        B b1 = new B();
        A a2 = new B(); // you can access what is declared in the type that used to store the reference(A) ,
                        // but you can use the methods of (B) if they are overridden in A

        B b2= (B) a2; // you can cast the reference to B, but you must be sure that a2 is actually an instance of B


        // a2 ,b2 are references to the same object in memory a2==b2 true

        a2.m();
        a2.x = 100;
        a2.y = "Hello";
        a2.show();
        a2.m();

        double x= 10.5;
        int y= (int) x;
        x=y;

        System.out.println(a2 ==b2);
        System.out.println("x: " + x + ", y: " + y);




    }
}
