package org.example.example;

public class Example<T> {

    public T x;


    public Example(){}
    public Example(T x)
    {
        this.x = x;
    }
    public void show() {
        System.out.println(this.x);
    }

    public T getX() {
        return x;
    }

    public void setX(T x) {
        this.x = x;
    }
    public  T count(T x)
    {
        Integer i=0;
        if(x instanceof Number)
        {
            i= (Integer) x;
            i++;
        }
        x= (T) i;
        System.out.println("count : " + x);
        return x;
    }
}
