package org.example;

public class Cat implements Comparable<Cat> {

    private  int age;
    private String name;

    public Cat(int age, String name) {
        this.age = age;
        this.name = name;
    }
    public Cat(int age) {
        this.age = age;
        this.name = "Unknown";
    }

    public Cat() {
    }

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

    @Override
    public int compareTo(Cat o) {
        // this is the current instance of Cat

        // <0 if the this < o
        // 0 if the this == o
        // >0 if the this > o
//        if(o.age>this.age)
//        {
//            return -1;
//        }else if (o.age<this.age) {
//            return 1;
//        }
        return -this.age+o.age; // descending order by age
        // return this.age - o.age; // ascending order by age
    }

    @Override
    public String toString() {
        return "Cat{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }
}
