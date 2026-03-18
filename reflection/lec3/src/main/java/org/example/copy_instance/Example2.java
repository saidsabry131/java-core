package org.example.copy_instance;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class Example2 {

    public static void main(String[] args) throws Exception {
        Cat c = new Cat();
        c.setName("Tom");

        Dog dog = copyInstance(c, Dog.class);

        System.out.println(dog.getName());
    }

    private static <T> T copyInstance(Object o, Class<T> cls) throws Exception
    {
        Constructor<T> cn = cls.getDeclaredConstructor();
        T res = cn.newInstance();


        Class<?> inputClass = o.getClass();
        Field[] fields = inputClass.getDeclaredFields();
        for (Field fld : fields)
        {
            fld.setAccessible(true);
            Field[] outputCls = cls.getDeclaredFields();
            for (Field out : outputCls)
            {
                out.setAccessible(true);
                if(out.getName().equals(fld.getName())&& out.getType().equals(fld.getType())){
                    out.set(res,fld.get(o));
                }
            }
        }



        return res;
    }
}
