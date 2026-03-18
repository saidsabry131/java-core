package org.example;

import org.example.annotation.Call;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Comparator;

public class Example2 {
    public static void main(String[] args) throws Exception {
        String clsName = "org.example.service.Product";

        Class<?> cls = Class.forName(clsName);
        Constructor<?> con = cls.getDeclaredConstructor();
        con.setAccessible(true);
        Object obj = con.newInstance();

        Method[] methods = cls.getDeclaredMethods();

        Arrays.stream(methods)
                .filter(x-> x.isAnnotationPresent(Call.class))
                .sorted(Comparator.comparingInt(o-> o.getAnnotation(Call.class).order()))
                .forEach(x-> {
                    try {
                        x.invoke(obj);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                });
//        for (Method m : methods)
//        {
//            if(m.isAnnotationPresent(Call.class))
//            {
//
//            }
//        }

    }
}
