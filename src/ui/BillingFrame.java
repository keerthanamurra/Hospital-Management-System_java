package ui;

import model.Bill;
import model.Patient;
import service.BillingService;
import service.PatientService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class BillingFrame extends JFrame {

    private JComboBox<String> patientBox;
    private JTextField doctorFeeField;
    private JTextField medicineFeeField;
    private JTextField totalField;
    private JTextField dateField;

    private ArrayList<Patient> patientList;

    public BillingFrame() {

        setTitle("Auto Billing");
        setSize(500, 360);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Billing Section", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 12, 12));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));
        form.setBackground(new Color(245, 248, 255));

        patientBox = new JComboBox<>();
        doctorFeeField = new JTextField();
        medicineFeeField = new JTextField();
        totalField = new JTextField();
        dateField = new JTextField("YYYY-MM-DD");

        doctorFeeField.setEditable(false);
        medicineFeeField.setEditable(false);
        totalField.setEditable(false);

        loadPatients();

        patientBox.addActionListener(e -> loadAutoBilling());

        form.add(new JLabel("Select Patient:"));
        form.add(patientBox);

        form.add(new JLabel("Doctor Fee:"));
        form.add(doctorFeeField);

        form.add(new JLabel("Medicine Cost:"));
        form.add(medicineFeeField);

        form.add(new JLabel("Total Amount:"));
        form.add(totalField);

        form.add(new JLabel("Date:"));
        form.add(dateField);

        add(form, BorderLayout.CENTER);

        JButton generateBtn = new JButton("Generate Bill");
        generateBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        generateBtn.setBackground(new Color(178, 34, 34));
        generateBtn.setForeground(Color.WHITE);

        generateBtn.addActionListener(e -> {
            try {
                int index = patientBox.getSelectedIndex();
                int patientId = patientList.get(index).getId();

                double doctorFee = Double.parseDouble(doctorFeeField.getText());
                double medFee = Double.parseDouble(medicineFeeField.getText());
                double total = doctorFee + medFee;

                Bill bill = new Bill(
                        patientId,
                        doctorFee,
                        medFee,
                        total,
                        dateField.getText().trim()
                );

                new BillingService().addBill(bill);

                JOptionPane.showMessageDialog(this,
                        "Bill generated successfully!\nTotal: ₹" + total);

                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Billing data not available",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel bottom = new JPanel();
        bottom.add(generateBtn);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ---------------- LOAD PATIENTS ----------------
    private void loadPatients() {
        patientList = new PatientService().getAllPatients();
        for (Patient p : patientList) {
            patientBox.addItem(p.getId() + " - " + p.getName());
        }
    }

    // ---------------- AUTO BILLING ----------------
    private void loadAutoBilling() {
        int index = patientBox.getSelectedIndex();
        if (index < 0) return;

        int patientId = patientList.get(index).getId();
        BillingService bs = new BillingService();

        double doctorFee = bs.getDoctorFee(patientId);
        double medFee = bs.getLatestMedicinePrice(patientId);

        doctorFeeField.setText(String.valueOf(doctorFee));
        medicineFeeField.setText(String.valueOf(medFee));
        totalField.setText(String.valueOf(doctorFee + medFee));
    }
}
