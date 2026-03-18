package org.example.example;

import java.io.*;
import java.util.Scanner;

public class Example3 {
    public static void main(String[] args) {
        File pdf = new File("C:\\Users\\said sabry\\Desktop\\bonus-lecture-spring-boot-rest-security-jpa-hibernate-bcrypt.pdf");
        File outTxt = new File("pdf_out.txt");

        try (
                Scanner scanner = new Scanner(new FileInputStream(pdf));
                PrintWriter writer = new PrintWriter(new FileOutputStream(outTxt))
        ) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                writer.println(line);
            }

            System.out.println("Done!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
