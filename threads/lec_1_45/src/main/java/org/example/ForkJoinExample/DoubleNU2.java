package org.example.ForkJoinExample;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveTask;

public class DoubleNU2 {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        List<Integer> list = List.of(1,2,3,4,5,6,7,8);
        DoubleNUList2 task = new DoubleNUList2(list);
        int res = pool.invoke(task);
        System.out.println("Final Result: " + res);
    }
}

class DoubleNUList2 extends RecursiveTask<Integer> {

    private List<Integer> list;

    public DoubleNUList2(List<Integer> list) {
        this.list = list;
    }

    @Override
    protected Integer compute() {
        if(list.size()<=2)
        {
            int sum=0;
            for (Integer integer : list) {
               // System.out.println(integer + " | " + Thread.currentThread().getName());
                sum+=integer;
            }
            return sum;
        }else {
            int mid = list.size() / 2;
            DoubleNUList2 leftTask = new DoubleNUList2(list.subList(0, mid));
            DoubleNUList2 rightTask = new DoubleNUList2(list.subList(mid, list.size()));
//
//            ForkJoinTask<Integer> lftRes = leftTask.fork();
//            ForkJoinTask<Integer> rghtRes = rightTask.fork();
//            System.out.println("Right Result: " + rghtRes.join() + " | " + Thread.currentThread().getName());
//            System.out.println("Left Result: " + lftRes.join() + " | " + Thread.currentThread().getName());
            leftTask.fork();
//            rightTask.fork();
            return leftTask.join() + rightTask.compute();
        }

    }
}