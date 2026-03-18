package org.example.repository;

import org.example.Entity.User;

import java.util.List;

public class UserFileRepo  {
   private final FileImpRepo<User> fileImpRepo;


    public UserFileRepo(FileImpRepo<User> fileImpRepo) {
        this.fileImpRepo = fileImpRepo;
    }
    public void save(User user) {
        fileImpRepo.save(user);
    }
    public User findById(String id) {
        return fileImpRepo.findById(java.util.UUID.fromString(id), User.class);
    }
    public void deleteById(String id) {
        fileImpRepo.deleteById(java.util.UUID.fromString(id));
    }
    public void update(User user) {
        fileImpRepo.update(user);
    }
    public void clearAll() {
        fileImpRepo.clearAll();
    }
    public boolean existsById(String id) {
        return fileImpRepo.existsById(java.util.UUID.fromString(id));
    }
    public List<User> findAll() {
        return fileImpRepo.findAll(User.class);
    }
}
