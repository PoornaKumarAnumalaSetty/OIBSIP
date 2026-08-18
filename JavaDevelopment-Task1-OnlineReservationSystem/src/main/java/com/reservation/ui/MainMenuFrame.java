package com.reservation.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main dashboard shown after successful login.
 */
public class MainMenuFrame extends JFrame {

    private final String username;

    public MainMenuFrame(String username) {
        this.username = username == null ? "" : username;
        setTitle("Online Train Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 400);
        setMinimumSize(new Dimension(420, 320));
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(16, 16, 16, 16));

        // Header
        JLabel header = new JLabel("ONLINE TRAIN RESERVATION", SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 20f));
        JLabel sub = new JLabel("SYSTEM", SwingConstants.CENTER);
        sub.setFont(sub.getFont().deriveFont(Font.BOLD, 14f));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.add(header);
        headerPanel.add(sub);
        headerPanel.setBorder(new EmptyBorder(8, 8, 12, 8));
        root.add(headerPanel, BorderLayout.NORTH);

        // Welcome
        JLabel welcome = new JLabel("Welcome, " + username + "!", SwingConstants.CENTER);
        welcome.setFont(welcome.getFont().deriveFont(Font.PLAIN, 16f));
        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.add(welcome, BorderLayout.CENTER);
        welcomePanel.setBorder(new EmptyBorder(8, 8, 8, 8));
        root.add(welcomePanel, BorderLayout.CENTER);

        // Buttons
        JPanel actions = new JPanel();
        actions.setLayout(new BoxLayout(actions, BoxLayout.Y_AXIS));
        actions.setBorder(new EmptyBorder(12, 80, 12, 80));

        Dimension btnSize = new Dimension(200, 45);

        JButton makeBtn = new JButton("MAKE RESERVATION");
        makeBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        makeBtn.setPreferredSize(btnSize);
        makeBtn.setMaximumSize(btnSize);
        makeBtn.setMinimumSize(btnSize);
        makeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open reservation frame and hide main menu
                ReservationFrame rf = new ReservationFrame(MainMenuFrame.this);
                rf.setVisible(true);
                MainMenuFrame.this.setVisible(false);
            }
        });

        JButton cancelBtn = new JButton("CANCEL RESERVATION");
        cancelBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        cancelBtn.setPreferredSize(btnSize);
        cancelBtn.setMaximumSize(btnSize);
        cancelBtn.setMinimumSize(btnSize);
        cancelBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Open cancellation frame and hide main menu
                CancellationFrame cf = new CancellationFrame(MainMenuFrame.this);
                cf.setVisible(true);
                MainMenuFrame.this.setVisible(false);
            }
        });

        JButton exitBtn = new JButton("EXIT");
        exitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitBtn.setPreferredSize(btnSize);
        exitBtn.setMaximumSize(btnSize);
        exitBtn.setMinimumSize(btnSize);
        exitBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(MainMenuFrame.this,
                        "Are you sure you want to exit?",
                        "Confirm Exit",
                        JOptionPane.YES_NO_OPTION);
                if (choice == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        actions.add(Box.createVerticalStrut(8));
        actions.add(makeBtn);
        actions.add(Box.createVerticalStrut(12));
        actions.add(cancelBtn);
        actions.add(Box.createVerticalStrut(12));
        actions.add(exitBtn);

        root.add(actions, BorderLayout.SOUTH);

        setContentPane(root);
    }
}
