package org.example.example4;

public class C<T extends Number> {


    public void method(T n) {
       int nn= n.intValue()*10;
       nn++;
        System.out.println("C.method: " + n);
        System.out.println("C.method: " + nn);
    }
}
