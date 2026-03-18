package org.example.example3;

public class Example3 {
    public static void main(String[] args)  {

        B<?> b = new B<>(100); // you cant change the value of b.x , ? extends Number
        System.out.println(b.x.getClass());// prints class java.lang.Integer

//        B<?> b2 = new B<Number>();
//        System.out.println(b2.x.getClass()); // throw NullPointerException

        // you cant use primitive types with generics
        //B<int> b3 = new B<>(100); // compile error


        B<? extends Number> b3 = new B<>(100);
        B<? super Number> b4 = new B<>(100);
        System.out.println(" b3 : "+b3.x.getClass());
        System.out.println(" b4 : "+b4.getClass());



    }
}
