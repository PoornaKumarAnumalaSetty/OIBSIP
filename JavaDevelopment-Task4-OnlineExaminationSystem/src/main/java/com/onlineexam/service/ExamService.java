package com.onlineexam.service;

import java.util.ArrayList;
import java.util.List;
import com.onlineexam.model.ExamResult;
import com.onlineexam.model.Question;
import com.onlineexam.model.User;

public class ExamService {
    public static final int EXAM_DURATION_SECONDS = 30 * 60;
    private final QuestionService questionService;
    private User currentUser;
    private List<Question> questions = new ArrayList<Question>();
    private List<Integer> selectedAnswers = new ArrayList<Integer>();
    private long startTime;
    private int remainingSeconds;

    public ExamService(QuestionService questionService) {
        this.questionService = questionService;
    }

    public void startExam(User user) {
        currentUser = user;
        questions = questionService.createExamQuestions();
        selectedAnswers = new ArrayList<Integer>();
        for (int i = 0; i < questions.size(); i++)
            selectedAnswers.add(0);
        remainingSeconds = EXAM_DURATION_SECONDS;
        startTime = System.currentTimeMillis();
    }

    public void setAnswer(int index, int answer) {
        if (index >= 0 && index < selectedAnswers.size() && answer >= 0 && answer <= 4)
            selectedAnswers.set(index, answer);
    }

    public ExamResult finishExam() {
        int correct = 0;
        int unanswered = 0;
        for (int i = 0; i < questions.size(); i++) {
            int answer = selectedAnswers.get(i);
            if (answer == 0)
                unanswered++;
            else if (answer == questions.get(i).getCorrectOption())
                correct++;
        }
        int incorrect = questions.size() - correct - unanswered;
        long elapsed = Math.max(0, (System.currentTimeMillis() - startTime) / 1000);
        long timeTaken = Math.min(EXAM_DURATION_SECONDS, elapsed);
        if (remainingSeconds == 0)
            timeTaken = EXAM_DURATION_SECONDS;
        return new ExamResult(questions.size(), correct, incorrect, unanswered, correct, timeTaken,
                new ArrayList<Question>(questions), new ArrayList<Integer>(selectedAnswers));
    }

    public void clearSession() {
        currentUser = null;
        questions.clear();
        selectedAnswers.clear();
        startTime = 0;
        remainingSeconds = 0;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public int getAnswer(int index) {
        return selectedAnswers.get(index);
    }

    public int getRemainingSeconds() {
        return remainingSeconds;
    }

    public void setRemainingSeconds(int seconds) {
        remainingSeconds = Math.max(0, seconds);
    }
}