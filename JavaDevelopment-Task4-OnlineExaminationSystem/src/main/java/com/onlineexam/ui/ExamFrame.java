package com.onlineexam.ui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;
import com.onlineexam.model.ExamResult;
import com.onlineexam.model.Question;
import com.onlineexam.service.AuthenticationService;
import com.onlineexam.service.ExamService;

public class ExamFrame extends JFrame {
    private final ExamService examService;
    private final AuthenticationService authenticationService;
    private final JLabel timerLabel = new JLabel();
    private final JLabel counterLabel = new JLabel();
    private final JTextArea questionText = new JTextArea();
    private final JRadioButton[] options = { new JRadioButton(), new JRadioButton(), new JRadioButton(),
            new JRadioButton() };
    private final ButtonGroup optionGroup = new ButtonGroup();
    private final JButton previousButton = new JButton("PREVIOUS");
    private final JButton nextButton = new JButton("NEXT");
    private final Timer timer;
    private int currentIndex;

    public ExamFrame(ExamService examService, AuthenticationService authenticationService) {
        this.examService = examService;
        this.authenticationService = authenticationService;
        timer = new Timer(1000, e -> tick());
        setTitle("Online Examination");
        setSize(760, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        buildUi();
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmClose();
            }
        });
        timerLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        timer.start();
        showQuestion();
    }

    private void buildUi() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBorder(BorderFactory.createEmptyBorder(18, 24, 18, 24));
        JPanel header = new JPanel(new BorderLayout());
        header.add(new JLabel("ONLINE EXAMINATION"), BorderLayout.WEST);
        header.add(timerLabel, BorderLayout.EAST);
        root.add(header, BorderLayout.NORTH);
        JPanel center = new JPanel(new BorderLayout(8, 8));
        counterLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        center.add(counterLabel, BorderLayout.NORTH);
        questionText.setName("questionText");
        questionText.setLineWrap(true);
        questionText.setWrapStyleWord(true);
        questionText.setEditable(false);
        questionText.setFont(new Font("SansSerif", Font.PLAIN, 17));
        questionText.setBackground(root.getBackground());
        questionText.setBorder(BorderFactory.createEmptyBorder(10, 4, 10, 4));
        center.add(new JScrollPane(questionText), BorderLayout.CENTER);
        JPanel answerPanel = new JPanel(new GridLayout(4, 1, 4, 4));
        for (JRadioButton option : options) {
            optionGroup.add(option);
            answerPanel.add(option);
        }
        center.add(answerPanel, BorderLayout.SOUTH);
        root.add(center, BorderLayout.CENTER);
        JPanel navigation = new JPanel(new BorderLayout());
        JPanel left = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        left.add(previousButton);
        left.add(nextButton);
        JButton submit = new JButton("SUBMIT EXAM");
        right.add(submit);
        navigation.add(left, BorderLayout.WEST);
        navigation.add(right, BorderLayout.EAST);
        root.add(navigation, BorderLayout.SOUTH);
        previousButton.addActionListener(e -> navigate(-1));
        nextButton.addActionListener(e -> navigate(1));
        submit.addActionListener(e -> confirmSubmit());
        add(root);
    }

    private void showQuestion() {
        Question question = examService.getQuestions().get(currentIndex);
        counterLabel.setText("Question " + (currentIndex + 1) + " of " + examService.getQuestions().size());
        questionText.setText(question.getQuestionText());
        options[0].setText("A. " + question.getOptionA());
        options[1].setText("B. " + question.getOptionB());
        options[2].setText("C. " + question.getOptionC());
        options[3].setText("D. " + question.getOptionD());
        optionGroup.clearSelection();
        int answer = examService.getAnswer(currentIndex);
        if (answer > 0)
            options[answer - 1].setSelected(true);
        previousButton.setEnabled(currentIndex > 0);
        nextButton.setEnabled(currentIndex < examService.getQuestions().size() - 1);
        updateTimerLabel();
    }

    private void saveAnswer() {
        for (int i = 0; i < options.length; i++)
            if (options[i].isSelected()) {
                examService.setAnswer(currentIndex, i + 1);
                return;
            }
        examService.setAnswer(currentIndex, 0);
    }

    private void navigate(int direction) {
        saveAnswer();
        int nextIndex = currentIndex + direction;
        if (nextIndex >= 0 && nextIndex < examService.getQuestions().size()) {
            currentIndex = nextIndex;
            showQuestion();
        }
    }

    private void tick() {
        int remaining = examService.getRemainingSeconds() - 1;
        examService.setRemainingSeconds(remaining);
        updateTimerLabel();
        if (remaining == 0)
            autoSubmit();
    }

    private void updateTimerLabel() {
        int seconds = examService.getRemainingSeconds();
        timerLabel.setText(String.format("Time Remaining: %02d:%02d", seconds / 60, seconds % 60));
    }

    private void confirmSubmit() {
        saveAnswer();
        int unanswered = 0;
        for (int i = 0; i < examService.getQuestions().size(); i++)
            if (examService.getAnswer(i) == 0)
                unanswered++;
        String message = unanswered > 0
                ? "You have " + unanswered + " unanswered questions.\n\nAre you sure you want to submit?"
                : "Are you sure you want to submit the examination?";
        if (JOptionPane.showConfirmDialog(this, message, "Submit Examination",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
            submitExam(false);
    }

    private void autoSubmit() {
        saveAnswer();
        JOptionPane.showMessageDialog(this, "Time is up!\n\nYour examination has been submitted automatically.",
                "Time Up", JOptionPane.INFORMATION_MESSAGE);
        submitExam(true);
    }

    private void confirmClose() {
        if (JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit?\n\nYour current examination will be submitted/ended if you quit.",
                "Quit Examination", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            saveAnswer();
            submitExam(false);
        }
    }

    private void submitExam(boolean ignored) {
        timer.stop();
        ExamResult result = examService.finishExam();
        new ResultFrame(result, examService, authenticationService).setVisible(true);
        dispose();
    }
}