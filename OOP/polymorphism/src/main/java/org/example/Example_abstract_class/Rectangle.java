package org.example.Example_abstract_class;

public  class  Rectangle extends Shape{
    int length;
    int width;
    @Override
    double area() {
        return length*width;
    }
}
