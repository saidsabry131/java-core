package org.example;

import org.example.Entity.Question;
import org.example.Entity.User;
import org.example.repository.FileImpRepo;
import org.example.repository.UserFileRepo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        File userFile = new File("users.txt");

        User user = new User("said","123", List.of(new Question("What is Java?", "A programming language")));
        User user1 = new User("said1","123", List.of(new Question("What is Java?", "A programming language")));
        User user2 = new User("said2","123", List.of(new Question("What is Java?", "A programming language")));

        FileImpRepo <User> userFileRepoImp = new FileImpRepo<>(userFile);
        UserFileRepo userFileRepo=new UserFileRepo(userFileRepoImp);
        System.out.println(userFileRepo.findById("ccdef6a2-2173-4644-8d4e-19eb5323b37d"));

        userFileRepo.findAll().forEach(System.out::println);


    }
}