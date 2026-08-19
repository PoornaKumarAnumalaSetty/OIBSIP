package com.onlineexam.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import com.onlineexam.model.Question;

public class QuestionService {
    private final List<Question> questionBank = new ArrayList<Question>();

    public QuestionService() {
        questionBank.add(new Question(1, "Which keyword is used to inherit a class in Java?", "implements", "extends",
                "inherits", "super", 2));
        questionBank.add(new Question(2, "Which collection does not allow duplicate elements?", "List", "ArrayList",
                "Set", "Vector", 3));
        questionBank.add(new Question(3, "Which method is the entry point of a Java application?", "start()", "run()",
                "main()", "execute()", 3));
        questionBank.add(new Question(4, "Which principle hides internal implementation details?", "Inheritance",
                "Encapsulation", "Polymorphism", "Compilation", 2));
        questionBank.add(new Question(5, "Which keyword is used to handle an exception?", "final", "throw", "static",
                "package", 2));
        questionBank.add(new Question(6, "Which interface is implemented by classes that can be sorted naturally?",
                "Runnable", "Serializable", "Comparable", "Cloneable", 3));
        questionBank.add(new Question(7, "What does JVM stand for?", "Java Variable Method", "Java Virtual Machine",
                "Java Verified Mode", "Java Visual Manager", 2));
        questionBank.add(new Question(8, "Which JDBC object is best suited for parameterized SQL?", "Statement",
                "PreparedStatement", "ResultSet", "Driver", 2));
        questionBank.add(new Question(9, "Which SQL command is used to retrieve rows?", "INSERT", "UPDATE", "SELECT",
                "DELETE", 3));
        questionBank.add(new Question(10, "What is the result of comparing String values in Java?", "Use == always",
                "Use equals()", "Use compare()", "Use same()", 2));
    }

    public List<Question> createExamQuestions() {
        List<Question> questions = new ArrayList<Question>(questionBank);
        Collections.shuffle(questions);
        return questions;
    }
}