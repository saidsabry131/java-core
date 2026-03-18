package org.example.repository;

import java.util.List;
import java.util.UUID;

public interface FileRepoInterface<T>{
    void save(T entity);
    T findById(UUID id, Class<T> tClass);
    void deleteById(UUID id);
    void update(T entity);
    void clearAll();
    boolean existsById(UUID id);
    List<T> findAll(Class<T> tClass);


}
