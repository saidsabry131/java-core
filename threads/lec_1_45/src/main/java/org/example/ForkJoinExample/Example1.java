package org.example.ForkJoinExample;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.Executors;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveAction;

public class Example1 {

    /*
       forkJoinPool  => thread pool for fork/join tasks

       fork => split task into smaller tasks recursively until manageable size
         join => combine results of smaller tasks

         task => t1(t1.1,t1.2), t2(t2.1,t2.2)

         RecursiveAction => no return value => equal to Runnable
            RecursiveTask => return value => equal to Callable
     */

    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
//
//        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
////        DoubleNUList task = new DoubleNUList(list);
////        pool.invoke(task);
//
//        example(list,list.size()-1);

        /// /////////////////
        File file = new File("test.txt");
        Scanner scanner= null;
        PrintWriter writer= null;
        try{
            scanner = new Scanner(file);
            List<String> lines = new ArrayList<>();
            while (scanner.hasNext())
            {
                lines.add(scanner.nextLine());
            }
            writer = new PrintWriter("out.txt");

//            FileTestFork task = new FileTestFork(scanner,writer);
            FileProcessWriter task = new FileProcessWriter(lines,writer,0,lines.size());
            pool.invoke(task);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        finally {
            if(scanner != null)
                scanner.close();
            if(writer != null)
                writer.close();
        }

    }

    static void example(List<Integer> ls,int n){


        if(n == -1)
            return;

        System.out.println(ls.get(n));
        example(ls,n-1);
    }
}
