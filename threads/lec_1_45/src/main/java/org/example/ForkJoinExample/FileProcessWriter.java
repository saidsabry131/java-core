package org.example.ForkJoinExample;

import java.io.File;
import java.io.PrintWriter;
import java.util.List;
import java.util.concurrent.RecursiveAction;

public class FileProcessWriter  extends RecursiveAction {
    List<String> lines;
    PrintWriter writer;
    int start;
    int end;

    public FileProcessWriter(List<String> lines, PrintWriter writer, int start, int end) {
        this.lines = lines;
        this.writer = writer;
        this.start = start;
        this.end = end;
    }
    @Override
    protected void compute() {
        if(end - start <=1){
            for (int i = start; i < end ; i++) {
                String line = lines.get(i);
                System.out.println(line + " | " + Thread.currentThread().getName());
                synchronized (lines) {
                    writer.println(line.toUpperCase());
                }

            }
        }else {
            int mid = (start + end) / 2;

            FileProcessWriter leftTask = new FileProcessWriter(lines, writer, start, mid);
            FileProcessWriter rightTask = new FileProcessWriter(lines, writer, mid, end);
            invokeAll(leftTask, rightTask); // fork + join => repeat recursively
        }

    }
}
