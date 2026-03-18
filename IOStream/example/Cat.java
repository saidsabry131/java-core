package org.example.example;

import java.io.Serial;
import java.io.Serializable;

public class Cat  implements Serializable  {
    @Serial
    private final static long serialVersionUID=1; //
    private  int age;
    private String name;
    private String color ;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Cat() {
    }

    public Cat(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Cat{" +
                "age=" + age +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                '}';
    }
}
