package org.example.example9;

import java.util.Random;

public class B<T> {
    // This T belongs to the class (used for instance variables or non-static methods)
    T a;

    // This is a static generic method
    // The <T> here is NOT the same as the class's T — it's a new generic type just for this method
    static <T> T m(T a) {
        System.out.println("aaa : " + a);
        return null;
    }

    // Another static generic method, using a different type name G
    // Again, G is local to this method only and not related to class's T
    static <G> G m2(G a) {
        System.out.println("aaa : " + a);
        return null;
    }
}
