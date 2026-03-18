package org.example;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Example1 {
    public static void main(String[] args) throws Throwable {
        Animal cat1 = new Cat();

        AnimalInvocationHandler invocationHandler =
                new AnimalInvocationHandler(cat1);

        Animal cat2 = (Animal) Proxy.newProxyInstance(
                Example1.class.getClassLoader()
                ,new Class[]{Animal.class},
                (x,m,ags)->{
                    System.out.println(":)");
                   cat1.makeSound();
                    System.out.println(":|");
                    return null;
                }
        );

        cat1.makeSound();
        cat2.makeSound();

//        System.out.println(cat1);
//        System.out.println(cat2);
    }
}