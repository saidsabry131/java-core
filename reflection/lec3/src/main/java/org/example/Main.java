package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;

public class Main {
    @MyAnnotation(name = "welom",value=100)
   public int x;// x = 0
    public static void main(String[] args) throws Exception {
//        x=150;
//        System.out.println(x);

        Class<?> cls = Class.forName("org.example.Main");
        Constructor<?> cn = cls.getDeclaredConstructor();
        Object obj = cn.newInstance();

        Field[] fields = cls.getFields();
        System.out.println(Arrays.toString(fields));
        Arrays.stream(fields)
                .filter(x->x.isAnnotationPresent(MyAnnotation.class))
                .forEach(x-> System.out.println(x.getAnnotation(MyAnnotation.class).name()));

    }
}