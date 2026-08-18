package com.reservation.ui;

import com.reservation.dao.ReservationDAO;
import com.reservation.dao.TrainDAO;
import com.reservation.model.Reservation;
import com.reservation.model.Train;
import com.reservation.util.PNRGenerator;
import com.reservation.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Reservation form for booking tickets.
 */
public class ReservationFrame extends JFrame {

    private final MainMenuFrame parent;

    private JTextField passengerNameField;
    private JTextField trainNumberField;
    private JTextField trainNameField;
    private JComboBox<String> classTypeBox;
    private JTextField journeyDateField;
    private JTextField sourceStationField;
    private JTextField destinationStationField;

    private final TrainDAO trainDAO = new TrainDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();

    public ReservationFrame(MainMenuFrame parent) {
        this.parent = parent;
        setTitle("Make Reservation");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 520);
        setMinimumSize(new Dimension(520, 480));
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel header = new JLabel("MAKE RESERVATION", SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 18f));
        root.add(header, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int row = 0;

        // Passenger Name
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Passenger Name"), gbc);
        passengerNameField = new JTextField(30);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(passengerNameField, gbc);

        // Train Number
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Train Number"), gbc);
        trainNumberField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(trainNumberField, gbc);

        // Train Name (read-only)
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Train Name"), gbc);
        trainNameField = new JTextField(30);
        trainNameField.setEditable(false);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(trainNameField, gbc);

        // Class Type
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Class Type"), gbc);
        String[] classes = { "General", "Sleeper", "AC 3 Tier", "AC 2 Tier", "AC First Class" };
        classTypeBox = new JComboBox<>(classes);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(classTypeBox, gbc);

        // Journey Date
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Journey Date (yyyy-MM-dd)"), gbc);
        journeyDateField = new JTextField(20);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(journeyDateField, gbc);

        // Source Station
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Source Station"), gbc);
        sourceStationField = new JTextField(30);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(sourceStationField, gbc);

        // Destination Station
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 0.2;
        form.add(new JLabel("Destination Station"), gbc);
        destinationStationField = new JTextField(30);
        gbc.gridx = 1;
        gbc.gridy = row++;
        gbc.weightx = 0.8;
        form.add(destinationStationField, gbc);

        root.add(form, BorderLayout.CENTER);

        // Buttons
        JButton bookBtn = new JButton("BOOK TICKET");
        JButton clearBtn = new JButton("CLEAR");
        JButton backBtn = new JButton("BACK");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 8));
        btnPanel.add(bookBtn);
        btnPanel.add(clearBtn);
        btnPanel.add(backBtn);

        root.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(root);

        // Train lookup on focus lost
        trainNumberField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                lookupTrain();
            }
        });

        // Book action
        bookBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                doBooking();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                parent.setVisible(true);
            }
        });
    }

    private void lookupTrain() {
        String tn = trainNumberField.getText();
        if (!ValidationUtil.isValidTrainNumber(tn)) {
            trainNameField.setText("");
            return;
        }
        try {
            int num = Integer.parseInt(tn.trim());
            Train t = trainDAO.getTrainByNumber(num);
            if (t != null) {
                trainNameField.setText(t.getTrainName());
            } else {
                trainNameField.setText("");
                JOptionPane.showMessageDialog(this, "Train not found.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            trainNameField.setText("");
        }
    }

    private void doBooking() {
        // Step 1: passenger name
        String passenger = passengerNameField.getText();
        if (!ValidationUtil.isValidPassengerName(passenger)) {
            JOptionPane.showMessageDialog(this, "Please enter a valid passenger name.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 2: train number
        String tn = trainNumberField.getText();
        if (!ValidationUtil.isValidTrainNumber(tn)) {
            JOptionPane.showMessageDialog(this, "Please enter a valid train number.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int trainNumber;
        try {
            trainNumber = Integer.parseInt(tn.trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid train number.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 3: retrieve train
        Train train = trainDAO.getTrainByNumber(trainNumber);
        if (train == null) {
            JOptionPane.showMessageDialog(this, "Train not found.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 4: train name available
        String trainName = trainNameField.getText();
        if (!ValidationUtil.isNotEmpty(trainName)) {
            JOptionPane.showMessageDialog(this, "Train name not available.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 5: class type
        String classType = (String) classTypeBox.getSelectedItem();
        if (!ValidationUtil.isValidClassType(classType)) {
            JOptionPane.showMessageDialog(this, "Please select a valid class type.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 6 & 7: journey date
        String journeyDate = journeyDateField.getText();
        if (!ValidationUtil.isValidDate(journeyDate)) {
            JOptionPane.showMessageDialog(this, "Please enter journey date in yyyy-MM-dd format.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!ValidationUtil.isFutureOrToday(journeyDate)) {
            JOptionPane.showMessageDialog(this, "Journey date cannot be in the past.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Step 8 & 9: stations
        String source = sourceStationField.getText();
        String dest = destinationStationField.getText();
        if (!ValidationUtil.isValidStation(source) || !ValidationUtil.isValidStation(dest)) {
            JOptionPane.showMessageDialog(this, "Please enter valid source and destination stations.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!ValidationUtil.areStationsDifferent(source, dest)) {
            JOptionPane.showMessageDialog(this, "Source and destination must be different.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // All validations passed - generate PNR and booking time
        String pnr = PNRGenerator.generateUniquePNR();
        LocalDateTime now = LocalDateTime.now();
        String bookingTime = now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

        Reservation reservation = new Reservation(pnr, passenger.trim(), trainNumber, train.getTrainName(), classType,
                journeyDate, source.trim(), dest.trim(), bookingTime);

        boolean created = reservationDAO.createReservation(reservation);
        if (created) {
            StringBuilder msg = new StringBuilder();
            msg.append("BOOKING CONFIRMED\n\n");
            msg.append(String.format("PNR             : %s\n", pnr));
            msg.append(String.format("Passenger Name  : %s\n", passenger.trim()));
            msg.append(String.format("Train Number    : %d\n", trainNumber));
            msg.append(String.format("Train Name      : %s\n", train.getTrainName()));
            msg.append(String.format("Class           : %s\n", classType));
            msg.append(String.format("Journey Date    : %s\n", journeyDate));
            msg.append(String.format("From            : %s\n", source.trim()));
            msg.append(String.format("To              : %s\n", dest.trim()));
            msg.append(String.format("Booking Time    : %s\n", bookingTime));

            JOptionPane.showMessageDialog(this, msg.toString(), "Booking Confirmed", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Unable to complete reservation.\nPlease try again.", "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearForm() {
        passengerNameField.setText("");
        trainNumberField.setText("");
        trainNameField.setText("");
        classTypeBox.setSelectedIndex(0);
        journeyDateField.setText("");
        sourceStationField.setText("");
        destinationStationField.setText("");
        passengerNameField.requestFocus();
    }
}
