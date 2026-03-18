package org.example.example;


import java.io.*;

public class Example1 {
    public static void main(String[] args) {
        Cat cat = new Cat(1,"meo");
        Cat cat1 = new Cat(1,"meo");

        File file = new File("output.txt");

        String x="welcome";

        try(FileOutputStream out = new FileOutputStream(file);
            ObjectOutputStream outObj = new ObjectOutputStream(out);
//            PrintWriter pw = new PrintWriter(file);

        )
        {
//            pw.print(cat1);
            outObj.writeObject(cat1);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
