package org.example.Example_abstract_class;

public abstract class Shape  {

    public static int x=0;
    public Shape()
    {
        x++;
    }
    double area;
    abstract double area();

    public  int getX() {
        return x;
    }
}
