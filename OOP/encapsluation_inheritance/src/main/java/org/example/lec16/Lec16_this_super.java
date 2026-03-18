package org.example.lec16;

public class Lec16_this_super {
    public static void main(String[] args) {
        B b=new B("100");
        b.x=100;

        A a1 = new A();

        B b2 = new B();
        A a2 = new B();

        b2.x = 10;
        b2.y = 30;

        a2.x = 20;
        ((B) a2).y=100;



    }
}
