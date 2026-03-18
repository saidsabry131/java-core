package org.example.interfaces.example1;

public class Cat extends Pet{
    public Cat() {
        super("Cat");
    }
    public void sayMeow() {
        System.out.println("Meow "+super.name);
    }
}
