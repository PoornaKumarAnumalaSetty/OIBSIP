package com.onlineexam.ui;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import com.onlineexam.model.ExamResult;
import com.onlineexam.model.Question;
import com.onlineexam.model.User;
import com.onlineexam.service.AuthenticationService;
import com.onlineexam.service.ExamService;

public class ResultFrame extends JFrame {
    private final ExamResult result;
    private final ExamService examService;
    private final AuthenticationService authenticationService;

    public ResultFrame(ExamResult result, ExamService examService, AuthenticationService authenticationService) {
        this.result = result;
        this.examService = examService;
        this.authenticationService = authenticationService;
        setTitle("Examination Result");
        setSize(650, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        buildUi();
    }

    private void buildUi() {
        User user = examService.getCurrentUser();
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));
        JLabel heading = new JLabel("EXAMINATION RESULT", JLabel.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        root.add(heading, BorderLayout.NORTH);
        String summary = "Student: " + (user == null ? "Student" : user.getDisplayName()) + "\n\nScore: "
                + result.getScore() + " / " + result.getTotalQuestions() + "\n\nCorrect Answers   : "
                + result.getCorrectAnswers() + "\nIncorrect Answers : " + result.getIncorrectAnswers()
                + "\nUnanswered        : " + result.getUnansweredQuestions() + "\nTime Taken        : "
                + format(result.getTimeTakenSeconds())
                + "\nTime Allowed      : 30:00\n\nANSWER BREAKDOWN\n----------------\n";
        StringBuilder breakdown = new StringBuilder(summary);
        for (int i = 0; i < result.getQuestions().size(); i++) {
            Question question = result.getQuestions().get(i);
            int answer = result.getSelectedAnswers().get(i);
            String status = answer == 0 ? "Unanswered"
                    : answer == question.getCorrectOption() ? "Correct" : "Incorrect";
            breakdown.append("Question ").append(question.getQuestionNumber()).append(": ").append(status)
                    .append(" | Your Answer: ").append(answer == 0 ? "Not Answered" : (char) ('A' + answer - 1))
                    .append(" | Correct Answer: ").append((char) ('A' + question.getCorrectOption() - 1)).append("\n");
        }
        JTextArea text = new JTextArea(breakdown.toString());
        text.setEditable(false);
        text.setFont(new Font("Monospaced", Font.PLAIN, 14));
        root.add(new JScrollPane(text), BorderLayout.CENTER);
        JButton logout = new JButton("LOGOUT");
        logout.addActionListener(e -> logout());
        JPanel footer = new JPanel();
        footer.add(logout);
        root.add(footer, BorderLayout.SOUTH);
        add(root);
    }

    private String format(long seconds) {
        return String.format("%02d:%02d", seconds / 60, seconds % 60);
    }

    private void logout() {
        if (JOptionPane.showConfirmDialog(this, "Return to the login screen?", "Logout",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            examService.clearSession();
            new LoginFrame(authenticationService, examService).setVisible(true);
            dispose();
        }
    }
}