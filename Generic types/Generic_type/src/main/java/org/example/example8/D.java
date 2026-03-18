package org.example.example8;

import java.sql.SQLOutput;

public class D <K> implements A<K>{
    @Override
    public K m1() {
        return null;
    }

    @Override
    public void m2(K a) {
        System.out.println("a : "+a);
    }
}
