package org.example.example2;

public class Main {
    public static void main(String[] args) {
        // anonymous class
        A<Number> a = new A<>(){
            // this class is extending A
             @Override
            public void show() {
                 x=100;
                System.out.println(" child A & x = " + x);
            }

        };
        a.show();

    }
}
