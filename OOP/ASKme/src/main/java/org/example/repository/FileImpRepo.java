package org.example.repository;

import org.example.Entity.Question;
import org.example.Entity.User;
import org.example.Mapper.UserMapper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class FileImpRepo<T> implements FileRepoInterface<T>{
    private final File file;
    private final PrintWriter printWriter;
    private final Scanner scanner;
    public FileImpRepo(File file) {
        this.file = file;
        try {
            this.printWriter = new PrintWriter(new FileOutputStream(file, true));
            this.scanner = new Scanner(file);
        } catch (Exception e) {
            throw new RuntimeException("Error initializing file repository: " + e.getMessage());
        }

    }

    @Override
    public void save(T entity) {
        System.out.println("file : "+ file.getAbsolutePath());
        printWriter.println(entity);
        System.out.println("Entity saved: " + entity);

        try {

        } catch (Exception e) {
            throw new RuntimeException("Error closing PrintWriter: " + e.getMessage());
        }finally {
            printWriter.flush();
        }
    }

    @Override
    public  T findById(UUID id,Class<T> tClass) {
        final UserMapper userMapper = new UserMapper();
        T entity = null;
        while(scanner.hasNext())
        {
            String line = scanner.nextLine();
            T user = userMapper.toUser(line, tClass);
            if(tClass==User.class)
            {
                User userEntity = (User) user;
                if(userEntity.getUserId().equals(id)) {
                    entity = user;
                    return entity;
                }
            }
            else{
                Question question= (Question) user;
                if(question.getId().equals(id)) {
                    entity = user;
                    return entity;
                }
            }
        }
        return null;
    }

    @Override
    public void deleteById(UUID id) {

    }

    @Override
    public void update(T entity) {

    }

    @Override
    public void clearAll() {

    }

    @Override
    public boolean existsById(UUID id) {
        return false;
    }

    @Override
    public List<T> findAll(Class<T> tClass) {
        List<T> entities = new ArrayList<>();
        while (scanner.hasNext())
        {
            String line = scanner.nextLine();
            final UserMapper userMapper = new UserMapper();
            if(tClass == User.class)
            {
                User user = userMapper.toUser(line, User.class);
                entities.add((T) user);
            }
            else if(tClass == Question.class)
            {
                Question question = userMapper.toUser(line, Question.class);
                entities.add((T) question);
            }
        }
        return entities;
    }
}
