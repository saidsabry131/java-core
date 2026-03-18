package org.example.mini_spring.SpringMain;

import org.example.mini_spring.aspect.Around;
import org.example.mini_spring.aspect.Aspect;
import org.example.mini_spring.beans.CalService;
import org.example.mini_spring.beans.Calculator;
import org.example.mini_spring.beans.MyCalcAspect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class SpringMain {
    public static void main(String[] args) throws Exception {

        Class<?> c1 = Class.forName("org.example.mini_spring.beans.CalService");
        Class<?> a1 = Class.forName("org.example.mini_spring.beans.MyCalcAspect");

        Object objservice = null;
        Object objAspect = null;
        if(c1.isAnnotationPresent(Component.class))
        {
            Constructor<?> con = c1.getDeclaredConstructor();
            objservice=con.newInstance();
        }

        if(a1.isAnnotationPresent(Component.class))
        {
            Constructor<?> con = a1.getDeclaredConstructor();
            objAspect=con.newInstance();
        }

        if(a1.isAnnotationPresent(Aspect.class))
        {
            objservice = Proxy.newProxyInstance(
                    SpringMain.class.getClassLoader(),
                    new Class[]{ Calculator.class},
                    new SpringInvocation(objservice,objAspect)
            );
        }

        Calculator calculator = (Calculator) objservice;


        var res = calculator.sum(100,50);
        System.out.println(res);


    }
}
