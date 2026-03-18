package org.example.mini_spring.SpringMain;

import org.example.mini_spring.aspect.Around;
import org.example.mini_spring.beans.CalService;
import org.example.mini_spring.beans.MyCalcAspect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class SpringInvocation implements InvocationHandler {
    private final Object calService;
    private final Object calcAspect;

    public SpringInvocation(Object calService , Object calcAspect) {
        this.calService = calService;
        this.calcAspect = calcAspect;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        Class<?> cls = calcAspect.getClass();
        Method[] methods = cls.getDeclaredMethods();
        for (var m: methods)
        {
            if(m.isAnnotationPresent(Around.class))
            {
               return method.invoke(calcAspect );
            }
        }
//        method.invoke(calService);

        return null;
    }
}
