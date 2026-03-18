package org.example.Entity;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

public class User implements Serializable {
    private UUID userId = UUID.randomUUID();
    private String name;
    private String password;
    boolean isAnonymous = false;
    private List<Question> questions;

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public UUID getUserId() {
        return userId;
    }
    public boolean isAnonymous() {
        return isAnonymous;
    }

    public void setAnonymous(boolean anonymous) {
        isAnonymous = anonymous;
    }



    public User() {
    }
    public User(String name, String password, List<Question> questions) {
        this.name = name;
        this.password = password;
        this.questions = questions;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Question> questions) {
        this.questions = questions;
    }

    @Override
    public String toString() {
        return "{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", isAnonymous=" + isAnonymous +
                ", questions=" + questions +
                '}';
    }
}
