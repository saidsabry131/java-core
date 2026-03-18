package org.example.example8;

public class C implements A<Integer>{
    @Override
    public Integer m1() {
        return 0;
    }

    @Override
    public void m2(Integer a) {
        System.out.println("a : "+a);
    }
}
