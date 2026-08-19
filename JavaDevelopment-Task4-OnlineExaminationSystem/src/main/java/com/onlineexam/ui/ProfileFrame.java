package com.onlineexam.ui;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import com.onlineexam.model.User;
import com.onlineexam.service.AuthenticationService;
import com.onlineexam.service.ExamService;

public class ProfileFrame extends JFrame {
    private final User user;
    private final AuthenticationService authenticationService;
    private final ExamService examService;
    private final JTextField displayNameField;
    private final JPasswordField newPasswordField = new JPasswordField(20);
    private final JPasswordField confirmPasswordField = new JPasswordField(20);

    public ProfileFrame(User user, AuthenticationService authenticationService, ExamService examService) {
        this.user = user;
        this.authenticationService = authenticationService;
        this.examService = examService;
        displayNameField = new JTextField(user.getDisplayName(), 20);
        setTitle("Student Profile");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setSize(500, 390);
        setLocationRelativeTo(null);
        buildUi();
    }

    private void buildUi() {
        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBorder(BorderFactory.createEmptyBorder(24, 40, 24, 40));
        content.add(new JLabel("STUDENT PROFILE", JLabel.CENTER), BorderLayout.NORTH);
        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(7, 5, 7, 5);
        c.anchor = GridBagConstraints.WEST;
        addRow(form, c, 0, "Username:", new JLabel(user.getUsername()));
        addRow(form, c, 1, "Display Name:", displayNameField);
        addRow(form, c, 2, "New Password:", newPasswordField);
        addRow(form, c, 3, "Confirm Password:", confirmPasswordField);
        content.add(form, BorderLayout.CENTER);
        JPanel buttons = new JPanel();
        JButton update = new JButton("UPDATE PROFILE");
        JButton start = new JButton("START EXAM");
        JButton logout = new JButton("LOGOUT");
        update.addActionListener(e -> saveProfile(false));
        start.addActionListener(e -> saveProfile(true));
        logout.addActionListener(e -> logout());
        buttons.add(update);
        buttons.add(start);
        buttons.add(logout);
        content.add(buttons, BorderLayout.SOUTH);
        add(content);
    }

    private void addRow(JPanel panel, GridBagConstraints c, int row, String label, java.awt.Component field) {
        c.gridx = 0;
        c.gridy = row;
        panel.add(new JLabel(label), c);
        c.gridx = 1;
        panel.add(field, c);
    }

    private boolean saveProfile(boolean startExam) {
        String displayName = displayNameField.getText().trim();
        String password = new String(newPasswordField.getPassword());
        String confirmation = new String(confirmPasswordField.getPassword());
        if (displayName.isEmpty()) {
            error("Display name cannot be empty.");
            return false;
        }
        if (!password.isEmpty() || !confirmation.isEmpty()) {
            if (password.isEmpty()) {
                error("Password cannot be empty.");
                return false;
            }
            if (!password.equals(confirmation)) {
                error("Passwords do not match.");
                return false;
            }
        }
        authenticationService.updateProfile(user, displayName, password);
        if (!startExam) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully.");
            newPasswordField.setText("");
            confirmPasswordField.setText("");
            return true;
        }
        examService.startExam(user);
        new ExamFrame(examService, authenticationService).setVisible(true);
        dispose();
        return true;
    }

    private void logout() {
        if (JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            examService.clearSession();
            new LoginFrame(authenticationService, examService).setVisible(true);
            dispose();
        }
    }

    private void error(String message) {
        JOptionPane.showMessageDialog(this, message, "Profile", JOptionPane.WARNING_MESSAGE);
    }
}