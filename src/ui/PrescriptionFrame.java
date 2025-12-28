package ui;

import model.Patient;
import model.Doctor;
import model.Prescription;
import service.PatientService;
import service.DoctorService;
import service.PrescriptionService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;

public class PrescriptionFrame extends JFrame {

    private JComboBox<String> patientBox;
    private JComboBox<String> doctorBox;
    private JComboBox<String> medicineBox;

    private JTextField otherMedicineField;
    private JTextField priceField;
    private JTextField dateField;
    private JTextField diagnosisField;

    private ArrayList<Patient> patientList;
    private ArrayList<Doctor> doctorList;

    private HashMap<String, Integer> medicinePriceMap;

    public PrescriptionFrame() {

        setTitle("Medical Prescription");
        setSize(560, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Medical Prescription", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(title, BorderLayout.NORTH);

        initMedicinePriceMap();

        JPanel form = new JPanel(new GridLayout(8, 2, 12, 12));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));
        form.setBackground(new Color(245, 248, 255));

        patientBox = new JComboBox<>();
        doctorBox = new JComboBox<>();
        medicineBox = new JComboBox<>();

        diagnosisField = new JTextField();
        otherMedicineField = new JTextField();

        priceField = new JTextField();
        priceField.setEditable(false); // default locked

        dateField = new JTextField("YYYY-MM-DD");

        loadPatients();
        loadDoctors();

        patientBox.addActionListener(e -> loadMedicinesByDisease());

        // 🔥 FIXED LOGIC HERE
        medicineBox.addActionListener(e -> {
            String selected = (String) medicineBox.getSelectedItem();

            if ("Others".equals(selected)) {
                otherMedicineField.setEditable(true);
                priceField.setEditable(true);     // ✅ unlock
                priceField.setText("");
            } else if (medicinePriceMap.containsKey(selected)) {
                otherMedicineField.setEditable(false);
                otherMedicineField.setText("");
                priceField.setEditable(false);    // 🔒 lock
                priceField.setText(
                        String.valueOf(medicinePriceMap.get(selected))
                );
            }
        });

        form.add(new JLabel("Select Patient:"));
        form.add(patientBox);

        form.add(new JLabel("Select Doctor:"));
        form.add(doctorBox);

        form.add(new JLabel("Diagnosis:"));
        form.add(diagnosisField);

        form.add(new JLabel("Medicine:"));
        form.add(medicineBox);

        form.add(new JLabel("Other Medicine:"));
        form.add(otherMedicineField);

        form.add(new JLabel("Medicine Price:"));
        form.add(priceField);

        form.add(new JLabel("Date:"));
        form.add(dateField);

        add(form, BorderLayout.CENTER);

        JButton saveBtn = new JButton("Save Prescription");
        saveBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        saveBtn.setBackground(new Color(34, 139, 34));
        saveBtn.setForeground(Color.WHITE);

        saveBtn.addActionListener(e -> savePrescription());

        JPanel bottom = new JPanel();
        bottom.add(saveBtn);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    // ---------------- SAVE ----------------
    private void savePrescription() {
        try {
            int pIndex = patientBox.getSelectedIndex();
            int dIndex = doctorBox.getSelectedIndex();

            int patientId = patientList.get(pIndex).getId();
            int doctorId = doctorList.get(dIndex).getId();

            String medicine =
                    "Others".equals(medicineBox.getSelectedItem())
                            ? otherMedicineField.getText()
                            : medicineBox.getSelectedItem().toString();

            Prescription prescription = new Prescription(
                    patientId,
                    doctorId,
                    diagnosisField.getText(),
                    medicine,
                    priceField.getText(),
                    dateField.getText()
            );

            new PrescriptionService().addPrescription(prescription);

            JOptionPane.showMessageDialog(this,
                    "Prescription saved successfully");

            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields properly",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ---------------- LOAD PATIENTS ----------------
    private void loadPatients() {
        patientList = new PatientService().getAllPatients();
        for (Patient p : patientList) {
            patientBox.addItem(p.getId() + " - " + p.getName());
        }
    }

    // ---------------- LOAD DOCTORS ----------------
    private void loadDoctors() {
        doctorList = new DoctorService().getAllDoctors();
        for (Doctor d : doctorList) {
            doctorBox.addItem(d.getName() + " (" + d.getSpecialization() + ")");
        }
    }

    // ---------------- MEDICINE LIST ----------------
    private void loadMedicinesByDisease() {
        medicineBox.removeAllItems();

        String disease = patientList.get(
                patientBox.getSelectedIndex()
        ).getDisease().toLowerCase();

        if (disease.contains("cough") || disease.contains("cold")) {
            addMedicines("Cough Syrup", "Cetirizine");
        } else if (disease.contains("fever")) {
            addMedicines("Paracetamol", "Crocin");
        } else if (disease.contains("heart")) {
            addMedicines("Aspirin", "Atorvastatin");
        } else {
            addMedicines("Vitamin C");
        }

        medicineBox.addItem("Others");
    }

    private void addMedicines(String... meds) {
        for (String m : meds) {
            medicineBox.addItem(m);
        }
    }

    // ---------------- PRICE MAP ----------------
    private void initMedicinePriceMap() {
        medicinePriceMap = new HashMap<>();
        medicinePriceMap.put("Cough Syrup", 80);
        medicinePriceMap.put("Cetirizine", 50);
        medicinePriceMap.put("Paracetamol", 40);
        medicinePriceMap.put("Crocin", 35);
        medicinePriceMap.put("Aspirin", 120);
        medicinePriceMap.put("Atorvastatin", 150);
        medicinePriceMap.put("Vitamin C", 25);
    }
}
