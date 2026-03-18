package org.example.Mapper;

import org.example.Entity.Question;
import org.example.Entity.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserMapper {


    public  <T> T toUser(String data, Class<T> tClass) {
        if(tClass == User.class)
        {
            return (T) parseUser(data);
        }
        else {
            return (T) parseQuestion(data);

        }
    }

    private User parseUser(String data) {
        User user = new User();

        // Extract userId
        Matcher userIdMatcher = Pattern.compile("userId=([\\w\\-]+)").matcher(data);
        if (userIdMatcher.find()) {
            user.setUserId(UUID.fromString(userIdMatcher.group(1)));
        }

        // Extract name
        Matcher nameMatcher = Pattern.compile("name='(.*?)'").matcher(data);
        if (nameMatcher.find()) {
            user.setName(nameMatcher.group(1));
        }

        // Extract password
        Matcher passwordMatcher = Pattern.compile("password='(.*?)'").matcher(data);
        if (passwordMatcher.find()) {
            user.setPassword(passwordMatcher.group(1));
        }

        // Extract isAnonymous
        Matcher anonMatcher = Pattern.compile("isAnonymous=(true|false)").matcher(data);
        if (anonMatcher.find()) {
            user.setAnonymous(Boolean.parseBoolean(anonMatcher.group(1)));
        }

        // Extract question blocks (each enclosed in `{...}`)
        List<Question> questions = new ArrayList<>();
        Matcher questionBlockMatcher = Pattern.compile("\\{id=([\\w\\-]+),\\s*questionText='(.*?)',\\s*answer='(.*?)'").matcher(data);

        while (questionBlockMatcher.find()) {
            String questionStr = questionBlockMatcher.group(0) + "}"; // closing brace assumed
            questions.add(parseQuestion(questionStr));
        }

        user.setQuestions(questions);

        return user;
    }


    private Question parseQuestion(String data) {
        Question question = new Question();

        // Extract id
        Matcher idMatcher = Pattern.compile("id=([\\w\\-]+)").matcher(data);
        if (idMatcher.find()) {
            question.setId(UUID.fromString(idMatcher.group(1)));
        }

        // Extract questionText
        Matcher questionTextMatcher = Pattern.compile("questionText='(.*?)'").matcher(data);
        if (questionTextMatcher.find()) {
            question.setQuestionText(questionTextMatcher.group(1));
        }

        // Extract answer
        Matcher answerMatcher = Pattern.compile("answer='(.*?)'").matcher(data);
        if (answerMatcher.find()) {
            question.setAnswer(answerMatcher.group(1));
        }

        return question;
    }

}
