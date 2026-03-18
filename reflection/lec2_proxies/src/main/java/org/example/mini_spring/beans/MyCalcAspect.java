package org.example.mini_spring.beans;

import org.example.mini_spring.SpringMain.Component;
import org.example.mini_spring.aspect.Around;
import org.example.mini_spring.aspect.Aspect;

@Component
@Aspect
public class MyCalcAspect {

    @Around
    public Object m()
    {
        return 100;
    }
}
