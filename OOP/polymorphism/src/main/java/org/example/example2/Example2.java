package org.example.example2;

public class Example2 {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();

        Cat cat1 = new Cat();
        // Upcasting => because Cat is a subclass of Animal,
        // we can assign a Cat object to an Animal reference.
        // because Animal is more general than Cat
        // cat is Animal reference to Cat object
        Animal a1 = cat1;

        Cat cat2 = (Cat) a1;// because the
        Cat cat3 = (Cat) dog;// This will throw a ClassCastException at runtime


        System.out.println(cat2==dog);
    }
}
