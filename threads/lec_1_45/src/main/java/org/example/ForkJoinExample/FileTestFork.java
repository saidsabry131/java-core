package org.example.ForkJoinExample;

import java.io.PrintWriter;
import java.util.Scanner;
import java.util.concurrent.RecursiveAction;

public class FileTestFork extends RecursiveAction {
    Scanner scanner;
    PrintWriter writer;

    public FileTestFork(Scanner scanner, PrintWriter writer) {
        this.scanner = scanner;
        this.writer = writer;
    }

    @Override
    protected void compute() {
        while (scanner.hasNextLine()) {
            Integer line = scanner.nextInt();
            writer.println(line*2);
        }
//        invokeAll();
        writer.close();

    }
}
