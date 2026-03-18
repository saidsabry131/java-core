package org.example.mini_spring.beans;

import org.example.mini_spring.SpringMain.Component;

@Component
public class CalService implements Calculator{
    @Override
    public int sum(int x, int y) {
        return x+y;
    }
}
