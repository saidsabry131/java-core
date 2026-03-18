package org.example.functions;

public class Example1 {
    public static void main(String[] args) {
        Eatable e1 = new Eatable() {
            @Override
            public void eat() {
                System.out.println("eat ");
            }
        };
        // equal
        Eatable e = ()->{
            System.out.println("eat");
        };

        e.eat();
    }
}
