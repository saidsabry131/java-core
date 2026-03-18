package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;

public class Example3 {
    public static void main(String[] args) throws Exception {
        String clsName = "org.example.service.Product";

        Class<?> cls = Class.forName(clsName);
        Constructor<?> con = cls.getDeclaredConstructor();
        con.setAccessible(true);
        Object obj = con.newInstance();

        Field[] fields = cls.getDeclaredFields();





        System.out.println("Fields:");
        for (Field field : fields) {
            field.setAccessible(true);
            if(field.getType() == String.class) {
                field.set(obj, "Sample Value");
            }
            System.out.println(" - " + field.getName() + " (Type: " + field.getType().getSimpleName() + ") Value: " + field.get(obj));
        }
    }
}
