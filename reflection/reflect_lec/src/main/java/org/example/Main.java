package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class Main {
    public static void main(String[] args) throws Exception {
        String clsName = "org.example.service.Product";
        Class<?> product = Class.forName(clsName); // Load the class dynamically

        Constructor<?> con1= product.getDeclaredConstructor(); // Get the default constructor
        Constructor<?> con= product.getDeclaredConstructor(int.class,String.class); // Get the constructor with specific parameter types

        con1.setAccessible(true); // Make the private constructor accessible
        Object obj1 = con1.newInstance(); // Create an instance using the default constructor

        Method  m = product.getDeclaredMethod("addProduct");// Get the method to be invoked

        m.invoke(obj1); // Invoke the method on the created instance
        System.out.println(obj1);


    }
}