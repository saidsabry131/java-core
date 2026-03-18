package org.example.Callable_example;

import java.util.concurrent.Callable;

public class SumNumber implements Callable<Integer> {
    private int x,y;
    public int p=10;

    public SumNumber(int x, int y) {
        this.x = x;
        this.y = y;
    }
    @Override
    public Integer call()  {
        System.out.println(Thread.currentThread().getName());
        return x+y;
    }
}
