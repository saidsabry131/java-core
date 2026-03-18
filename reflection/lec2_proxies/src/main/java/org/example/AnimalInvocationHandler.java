package org.example;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class AnimalInvocationHandler implements InvocationHandler {

    private Animal animal;
    public AnimalInvocationHandler(Animal animal)
    {
        this.animal=animal;
    }
    // what code should do in proxy when call the object that proxy is before it
    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // before call real method
        System.out.println(":)");

        // call real method
         method.invoke(animal, args);

        // before call real method
        System.out.println(":|" );
        return null;
    }
}
