package com.onlineexam;

import javax.swing.SwingUtilities;
import com.onlineexam.service.AuthenticationService;
import com.onlineexam.service.ExamService;
import com.onlineexam.service.QuestionService;
import com.onlineexam.ui.LoginFrame;

public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                AuthenticationService authenticationService = new AuthenticationService();
                QuestionService questionService = new QuestionService();
                ExamService examService = new ExamService(questionService);
                new LoginFrame(authenticationService, examService).setVisible(true);
            }
        });
    }
}