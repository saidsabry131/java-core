package org.example.Callable_example;

import java.util.concurrent.*;

public class Example11 {
    public static void main(String[] args) {
        SumNumber sumNumber = new SumNumber(100,200);
        Callable<Integer> callable1 = new SumNumber(100,200);
//        callable1.
        ExecutorService ex = Executors.newFixedThreadPool(2);

        Callable<?> callable = ()->{
            return 100 * 200;
        };
        Future<Integer> f;
        try {
          f = ex.submit(sumNumber);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            ex.shutdown();
        }

        try {
            System.out.println(f.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
