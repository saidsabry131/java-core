package org.example.ForkJoinExample;

import java.util.List;
import java.util.concurrent.RecursiveAction;

public class DoubleNUList extends RecursiveAction {
    List<Integer> list;

    public DoubleNUList(List<Integer> list) {
        this.list = list;
    }

    public List<Integer> getList() {
        return list;
    }

    public void setList(List<Integer> list) {
        this.list = list;
    }

    @Override
    protected void compute() {
        int size = list.size();
//        System.out.print( "size : "+size );
        if(size <= 2) { // base case
            for(int i=0; i<size; i++) {
                list.set(i, list.get(i) * 2);
                System.out.println(list.get(i)+" " + Thread.currentThread().getName() + " | ");
            }
            return;
        }
        int mid = size / 2;
        List<Integer> left = list.subList(0, mid);
        List<Integer> right = list.subList(mid, size);

        DoubleNUList task1 = new DoubleNUList(left);
        DoubleNUList task2 = new DoubleNUList(right);

        invokeAll(task1, task2);

    }
}
