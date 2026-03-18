package org.example.example;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Example2 {
    public static void main(String[] args) throws FileNotFoundException {
        Cat cat =null;
        try(ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("output.txt")
                    )
        ) {
            cat = (Cat) in.readObject();
            System.out.println(cat);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
