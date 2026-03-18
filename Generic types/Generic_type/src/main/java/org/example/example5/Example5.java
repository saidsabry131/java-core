package org.example.example5;

public class Example5 {
    public static void main(String[] args) {
        D<String,Double,Number> d=new D<>();// clean code using diamond operator <>
        D <String,Double,String> d1=new D<String,Double,String>();
        D d3=new D();
        D<?,?,?> d4=new D<String,Double,Number>();
        D<?,?,?> d5=new D<>();

    }
}
