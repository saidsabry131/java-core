package org.example;

import org.example.example.Example;

public class Main  {



    public static void main(String[] args) {
        Example<?> example=new Example<Integer>();
        Example<? extends Number> example2=new Example<Integer>();
        Example<? super Integer> example3=new Example<Number>();
        example3.x=100;

        int y= (int) example3.x;
        System.out.println(y);

        int m=0;
        example3.count(y);

        /*
        when we use ? extends Number,?,
         we can only read from the object, not write to it.
         you cant change anymore this value

         when we use ? super Integer,INTEGER,
         we can change the value of the object


        why we use ? super integer  can change the value of the object?
        because the super keyword is used to refer to the parent class or superclass of the current class.

        super also know the type of parent class

        "extends" = للقراءة فقط / "super" = للكتابة

         */


    }
}