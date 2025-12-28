package ui;

import service.PatientService;
import service.DoctorService;
import service.AppointmentService;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class MainFrame extends JFrame {

    private JLabel clockLabel;
    private JLabel statusLabel;

    public MainFrame() {

        setTitle("Hospital Management System");
        setSize(950, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= HEADER =================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(30, 58, 138));
        header.setPreferredSize(new Dimension(950, 90));

        JLabel title = new JLabel("Hospital Management System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.CENTER);

        clockLabel = new JLabel("", JLabel.RIGHT);
        clockLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        clockLabel.setForeground(Color.WHITE);
        clockLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 20));
        header.add(clockLabel, BorderLayout.SOUTH);

        add(header, BorderLayout.NORTH);
        startClock();

        // ================= CONTENT =================
        JPanel content = new JPanel(new GridLayout(3, 3, 30, 30));
        content.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        content.setBackground(new Color(235, 240, 250));

        int patientCount = new PatientService().getAllPatients().size();
        int doctorCount = new DoctorService().getAllDoctors().size();
        int appointmentCount = new AppointmentService().getAllAppointments().size();

        content.add(createCard("➕", "Add Patient", "Register a new patient",
                () -> new AddPatientFrame()));

        content.add(createCard("👁", "View Patients (" + patientCount + ")", "View all patients",
                () -> new ViewPatientFrame()));

        content.add(createCard("📜", "Patient History", "View patient medical history",
                () -> new PatientHistoryFrame()));

        content.add(createCard("➕", "Add Doctor", "Register a new doctor",
                () -> new DoctorFrame()));

        content.add(createCard("👨‍⚕️", "View Doctors (" + doctorCount + ")", "View all doctors",
                () -> new ViewDoctorFrame()));

        content.add(createCard("📅", "Book Appointment (" + appointmentCount + ")", "Schedule an appointment",
                () -> new AppointmentFrame()));

        content.add(createCard("💊", "Prescription", "Create medical prescription",
                () -> new PrescriptionFrame()));

        content.add(createCard("💳", "Billing", "Generate patient bill",
                () -> new BillingFrame()));

        content.add(createCard("❌", "Exit", "Close application",
                () -> System.exit(0)));

        add(content, BorderLayout.CENTER);

        // ================= STATUS BAR =================
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(220, 225, 235));
        statusBar.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        statusLabel = new JLabel("Status: Ready");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        JLabel dateLabel = new JLabel(
                new SimpleDateFormat("dd MMM yyyy").format(new Date()),
                JLabel.RIGHT
        );

        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(dateLabel, BorderLayout.EAST);

        add(statusBar, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ================= CARD =================
    private JPanel createCard(String icon, String text, String tooltip, Runnable action) {

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(30, 58, 138), 2));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.setToolTipText(tooltip);

        JLabel iconLabel = new JLabel(icon, JLabel.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 42));
        iconLabel.setForeground(new Color(30, 58, 138));

        JLabel textLabel = new JLabel(text, JLabel.CENTER);
        textLabel.setFont(new Font("Segoe UI", Font.BOLD, 16));
        textLabel.setForeground(new Color(30, 58, 138));

        card.add(iconLabel, BorderLayout.CENTER);
        card.add(textLabel, BorderLayout.SOUTH);

        card.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseClicked(java.awt.event.MouseEvent e) {
                statusLabel.setText("Status: Opening " + text);
                action.run();
            }

            public void mouseEntered(java.awt.event.MouseEvent e) {
                card.setBackground(new Color(245, 248, 255));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                card.setBackground(Color.WHITE);
            }
        });

        return card;
    }

    // ================= CLOCK =================
    private void startClock() {
        Timer timer = new Timer(1000, e -> {
            clockLabel.setText(
                    new SimpleDateFormat("EEEE, hh:mm:ss a").format(new Date())
            );
        });
        timer.start();
    }
}
