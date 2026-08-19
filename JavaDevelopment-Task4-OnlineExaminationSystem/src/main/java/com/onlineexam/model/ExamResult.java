package com.onlineexam.model;

import java.util.Collections;
import java.util.List;

public class ExamResult {
    private final int totalQuestions;
    private final int correctAnswers;
    private final int incorrectAnswers;
    private final int unansweredQuestions;
    private final int score;
    private final long timeTakenSeconds;
    private final List<Question> questions;
    private final List<Integer> selectedAnswers;

    public ExamResult(int totalQuestions, int correctAnswers, int incorrectAnswers,
            int unansweredQuestions, int score, long timeTakenSeconds,
            List<Question> questions, List<Integer> selectedAnswers) {
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
        this.unansweredQuestions = unansweredQuestions;
        this.score = score;
        this.timeTakenSeconds = timeTakenSeconds;
        this.questions = Collections.unmodifiableList(questions);
        this.selectedAnswers = Collections.unmodifiableList(selectedAnswers);
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }

    public int getUnansweredQuestions() {
        return unansweredQuestions;
    }

    public int getScore() {
        return score;
    }

    public long getTimeTakenSeconds() {
        return timeTakenSeconds;
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public List<Integer> getSelectedAnswers() {
        return selectedAnswers;
    }
}