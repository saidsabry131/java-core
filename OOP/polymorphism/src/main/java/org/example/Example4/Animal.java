package org.example.Example4;

public class Animal {
    public int age;
    public String name;
    void eat(){
        System.out.println("eating...");
    }
    void sleep(){
        System.out.println("sleeping...");
    }

    @Override
    public String toString() {
        return "Animal{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
