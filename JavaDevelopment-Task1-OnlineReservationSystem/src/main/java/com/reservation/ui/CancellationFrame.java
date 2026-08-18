package com.reservation.ui;

import com.reservation.dao.ReservationDAO;
import com.reservation.model.Reservation;
import com.reservation.util.ValidationUtil;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Cancellation screen to fetch and cancel reservations by PNR.
 */
public class CancellationFrame extends JFrame {

    private final MainMenuFrame parent;
    private JTextField pnrField;
    private JButton fetchBtn;
    private JButton confirmBtn;
    private JButton clearBtn;
    private JButton backBtn;

    private JLabel detailsLabel;

    private final ReservationDAO reservationDAO = new ReservationDAO();
    private Reservation currentReservation = null;

    public CancellationFrame(MainMenuFrame parent) {
        this.parent = parent;
        setTitle("Cancel Reservation");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(560, 520);
        setMinimumSize(new Dimension(520, 420));
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBorder(new EmptyBorder(12, 12, 12, 12));

        JLabel header = new JLabel("CANCEL RESERVATION", SwingConstants.CENTER);
        header.setFont(header.getFont().deriveFont(Font.BOLD, 18f));
        root.add(header, BorderLayout.NORTH);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        top.add(new JLabel("PNR Number"));
        pnrField = new JTextField(20);
        top.add(pnrField);
        fetchBtn = new JButton("FETCH BOOKING");
        top.add(fetchBtn);
        // place the PNR input at the top
        root.add(top, BorderLayout.NORTH);

        detailsLabel = new JLabel(buildEmptyDetailsHtml());
        detailsLabel.setFont(detailsLabel.getFont().deriveFont(Font.PLAIN, 13f));
        detailsLabel.setBorder(new EmptyBorder(12, 12, 12, 12));
        JPanel middle = new JPanel(new BorderLayout());
        middle.add(detailsLabel, BorderLayout.CENTER);
        // booking details go in the center of the window
        root.add(middle, BorderLayout.CENTER);

        confirmBtn = new JButton("CONFIRM CANCELLATION");
        confirmBtn.setEnabled(false);
        clearBtn = new JButton("CLEAR");
        backBtn = new JButton("BACK");

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        btnPanel.add(confirmBtn);
        btnPanel.add(clearBtn);
        btnPanel.add(backBtn);
        root.add(btnPanel, BorderLayout.SOUTH);

        setContentPane(root);

        fetchBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                fetchBooking();
            }
        });

        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmCancellation();
            }
        });

        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearAll();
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

    private void fetchBooking() {
        String pnr = pnrField.getText();
        if (!ValidationUtil.isValidPNR(pnr)) {
            JOptionPane.showMessageDialog(this, "Please enter a valid 10-digit PNR.", "Validation",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Reservation res = reservationDAO.getReservationByPNR(pnr);
        if (res == null) {
            JOptionPane.showMessageDialog(this, "No reservation found for this PNR.", "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            currentReservation = null;
            detailsLabel.setText(buildEmptyDetailsHtml());
            confirmBtn.setEnabled(false);
        } else {
            currentReservation = res;
            detailsLabel.setText(buildDetailsHtml(res));
            confirmBtn.setEnabled(true);
        }
    }

    private void confirmCancellation() {
        if (currentReservation == null)
            return;
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this reservation?", "Confirm",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            boolean ok = reservationDAO.cancelReservation(currentReservation.getPnr());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Reservation cancelled successfully.", "Success",
                        JOptionPane.INFORMATION_MESSAGE);
                clearAll();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to cancel the reservation.\nPlease try again.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearAll() {
        pnrField.setText("");
        currentReservation = null;
        detailsLabel.setText(buildEmptyDetailsHtml());
        confirmBtn.setEnabled(false);
    }

    private String buildEmptyDetailsHtml() {
        return "<html><i>No booking selected.</i></html>";
    }

    private String buildDetailsHtml(Reservation r) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html>");
        sb.append("<b>Booking Details</b><br/><br/>");
        sb.append(String.format("PNR: %s<br/>", r.getPnr()));
        sb.append(String.format("Passenger: %s<br/>", r.getPassengerName()));
        sb.append(String.format("Train Number: %d<br/>", r.getTrainNumber()));
        sb.append(String.format("Train Name: %s<br/>", r.getTrainName()));
        sb.append(String.format("Class: %s<br/>", r.getClassType()));
        sb.append(String.format("Journey Date: %s<br/>", r.getJourneyDate()));
        sb.append(String.format("From: %s<br/>", r.getSourceStation()));
        sb.append(String.format("To: %s<br/>", r.getDestinationStation()));
        sb.append(String.format("Booking Time: %s<br/>", r.getBookingTime()));
        sb.append("</html>");
        return sb.toString();
    }
}
