package org.example.lec16;

public class B extends A{
    int y;
    public B() {

        System.out.println("B constructor");
    }
    public  B(int x)
    {
        super(x);
        System.out.println("M method");
    }
    public B(String x)
    {
        this(100);
        System.out.println(x);
    }


}
