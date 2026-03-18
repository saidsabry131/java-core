package org.example.Example4;

public class Example4 {
    public static void main(String[] args) {
        Animal dog = new Dog();
        dog.age=10;
        dog.name="Tommy";
//        dog.namee="Rocky";
        dog.eat();
        dog.sleep();
        System.out.println(dog);
//        dog.play();
    }
}
