package com.onlineexam.model;

public class Question {
    private final int questionNumber;
    private final String questionText;
    private final String optionA;
    private final String optionB;
    private final String optionC;
    private final String optionD;
    private final int correctOption;

    public Question(int questionNumber, String questionText, String optionA, String optionB,
            String optionC, String optionD, int correctOption) {
        this.questionNumber = questionNumber;
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctOption = correctOption;
    }

    public int getQuestionNumber() {
        return questionNumber;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public int getCorrectOption() {
        return correctOption;
    }

    public String getOption(int option) {
        switch (option) {
            case 1:
                return optionA;
            case 2:
                return optionB;
            case 3:
                return optionC;
            case 4:
                return optionD;
            default:
                return "Not Answered";
        }
    }
}