package org.example.ForkJoinExample;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class FExample {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        Fibonacci fibonacci = new Fibonacci(0);
       int res =  pool.invoke(fibonacci);
        int res2 = f(0);
        System.out.println("res : " + res);

        System.out.println("res 2 : " + res2);
    }

    static int f(int n)
    {
        if(n<=1)
        {
            return n;
        }else {
            return f(n-1)+f(n-2);
        }
    }
}

class Fibonacci extends RecursiveTask<Integer>{
    int n;

    public Fibonacci(int n) {
        this.n = n;
    }

    @Override
    protected Integer compute() {
        if(n<=1)
        {
            return n;
        }else{
            Fibonacci t1 = new Fibonacci(n-1);
            Fibonacci t2 = new Fibonacci(n-2);

            t1.fork(); // separate  thread

            return t2.compute()+t1.join();
        }
//        return 0;
    }
}
