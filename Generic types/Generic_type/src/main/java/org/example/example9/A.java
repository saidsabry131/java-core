package org.example.example9;

public class A {

    <T>  T m1(T a)
    {
        return a;
    }

    static <T> void show (T a)
    {
        System.out.println(" a : "+a);
    }

    <T> void doSmth(T a, Class<T> c) {
        System.out.println(" a : " + a + " \n c : " + c.getName());
    }

    <T,G> T m3(G g)
    {
        return null;
    }


}
