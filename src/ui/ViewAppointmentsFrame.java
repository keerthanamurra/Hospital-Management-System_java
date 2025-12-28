package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewAppointmentsFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewAppointmentsFrame() {

        setTitle("View Appointments");
        setSize(650, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        /* ================= HEADER ================= */
        JLabel title = new JLabel("📋 Appointment List", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(63, 81, 181)); // indigo
        header.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
        header.add(title);

        add(header, BorderLayout.NORTH);

        /* ================= TABLE ================= */
        model = new DefaultTableModel(
                new String[]{"Patient Name", "Disease", "Doctor", "Date"}, 0
        );

        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setRowHeight(24);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        table.getTableHeader().setBackground(new Color(224, 224, 224));

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(new Color(245, 247, 250));
        center.add(scrollPane, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        /* ================= LOAD DATA ================= */
        loadAppointments();

        setVisible(true);
    }

    /* ================= LOAD APPOINTMENTS ================= */
    private void loadAppointments() {

        model.setRowCount(0);

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "SELECT patient_name, disease, doctor, appointment_date FROM appointment");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString("patient_name"),
                        rs.getString("disease"),
                        rs.getString("doctor"),
                        rs.getString("appointment_date")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to load appointments",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
