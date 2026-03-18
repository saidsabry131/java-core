package org.example.interfaces.example1;

public class Example4 {
    public static void main(String[] args) {
        Pet pet = new Cat();
        System.out.println(pet.name);

        Pet pet1=new Pet("ndkn"){};
        pet=pet1;
        System.out.println(pet.name);
    }
}
