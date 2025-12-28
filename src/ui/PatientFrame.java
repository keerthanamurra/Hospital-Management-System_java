package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientFrame extends JFrame {

    private JTextField nameField, ageField;
    private JComboBox<String> genderBox, diseaseBox;

    public PatientFrame() {

        setTitle("Add Patient");
        setSize(500, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        /* ================= HEADER ================= */
        JLabel title = new JLabel("➕ Add Patient", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setForeground(Color.WHITE);

        JPanel header = new JPanel();
        header.setBackground(new Color(76, 175, 80)); // green
        header.setBorder(BorderFactory.createEmptyBorder(18, 10, 18, 10));
        header.add(title);

        add(header, BorderLayout.NORTH);

        /* ================= FORM ================= */
        JPanel form = new JPanel(new GridLayout(4, 2, 15, 15));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)),
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        ));
        form.setBackground(Color.WHITE);

        nameField = new JTextField();
        ageField = new JTextField();

        genderBox = new JComboBox<>(new String[]{
                "Select Gender", "Male", "Female", "Other"
        });

        diseaseBox = new JComboBox<>(new String[]{
                "Select Disease",
                "Cardiology",
                "Neurology",
                "Orthopedics",
                "Dermatology",
                "ENT",
                "General Physician"
        });

        form.add(new JLabel("Patient Name:"));
        form.add(nameField);

        form.add(new JLabel("Age:"));
        form.add(ageField);

        form.add(new JLabel("Gender:"));
        form.add(genderBox);

        form.add(new JLabel("Disease:"));
        form.add(diseaseBox);

        JPanel centerWrapper = new JPanel(new BorderLayout());
        centerWrapper.setBackground(new Color(245, 247, 250));
        centerWrapper.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        centerWrapper.add(form, BorderLayout.CENTER);

        add(centerWrapper, BorderLayout.CENTER);

        /* ================= BUTTONS ================= */
        JButton addBtn = new JButton("Save Patient");
        JButton cancelBtn = new JButton("Cancel");

        styleButton(addBtn, new Color(33, 150, 243));
        styleButton(cancelBtn, new Color(158, 158, 158));

        addBtn.addActionListener(e -> addPatient());
        cancelBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(245, 247, 250));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        btnPanel.add(addBtn);
        btnPanel.add(cancelBtn);

        add(btnPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    /* ================= ADD PATIENT LOGIC ================= */
    private void addPatient() {

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String gender = (String) genderBox.getSelectedItem();
        String disease = (String) diseaseBox.getSelectedItem();

        if (name.isEmpty() || ageText.isEmpty()
                || genderBox.getSelectedIndex() == 0
                || diseaseBox.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all fields",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a number",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        try (Connection con = DBConnection.getConnection()) {

            String sql =
                    "INSERT INTO patient (name, age, gender, disease) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, disease);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Patient added successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

            dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(
                    this,
                    "Failed to add patient",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    /* ================= BUTTON STYLE ================= */
    private void styleButton(JButton btn, Color bg) {
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }
}
