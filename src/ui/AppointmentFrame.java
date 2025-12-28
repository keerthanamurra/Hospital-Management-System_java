package ui;

import model.Appointment;
import model.Patient;
import model.Doctor;
import service.AppointmentService;
import service.PatientService;
import service.DoctorService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class AppointmentFrame extends JFrame {

    private JComboBox<String> patientBox;
    private JComboBox<String> doctorBox;

    private ArrayList<Patient> patientList;
    private ArrayList<Doctor> doctorList;

    public AppointmentFrame() {

        setTitle("Book Appointment");
        setSize(600, 480);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Book Appointment", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(5, 2, 14, 14));
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));
        form.setBackground(new Color(245, 248, 255));

        patientBox = new JComboBox<>();
        doctorBox = new JComboBox<>();

        JTextField diseaseField = new JTextField();
        diseaseField.setEditable(false);

        JTextField dateField = new JTextField("YYYY-MM-DD");
        JTextField timeField = new JTextField("HH:MM");

        loadPatients();

        patientBox.addActionListener(e -> {
            int index = patientBox.getSelectedIndex();
            if (index >= 0) {
                String disease = patientList.get(index).getDisease();
                diseaseField.setText(disease);

                loadDoctorsStrict(disease);
            }
        });

        form.add(new JLabel("Select Patient:"));
        form.add(patientBox);

        form.add(new JLabel("Disease:"));
        form.add(diseaseField);

        form.add(new JLabel("Select Doctor:"));
        form.add(doctorBox);

        form.add(new JLabel("Date:"));
        form.add(dateField);

        form.add(new JLabel("Time:"));
        form.add(timeField);

        add(form, BorderLayout.CENTER);

        JButton confirmBtn = new JButton("Confirm Appointment");
        confirmBtn.setBackground(new Color(65, 105, 225));
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        confirmBtn.addActionListener(e -> {
            try {
                int pIndex = patientBox.getSelectedIndex();
                int dIndex = doctorBox.getSelectedIndex();

                if (doctorList.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "No suitable doctor available",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Appointment appt = new Appointment(
                        patientList.get(pIndex).getId(),
                        doctorList.get(dIndex).getId(),
                        dateField.getText(),
                        timeField.getText()
                );

                new AppointmentService().addAppointment(appt);

                JOptionPane.showMessageDialog(this,
                        "Appointment booked successfully!");
                dispose();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Please fill all details",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel bottom = new JPanel();
        bottom.add(confirmBtn);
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

    // ---------------- STRICT DISEASE → DOCTOR ----------------
    private void loadDoctorsStrict(String disease) {

        doctorBox.removeAllItems();
        doctorList = new ArrayList<>();

        disease = disease.toLowerCase();

        for (Doctor d : new DoctorService().getAllDoctors()) {

            String spec = d.getSpecialization().toLowerCase();

            // ❤️ HEART → CARDIOLOGY ONLY
            if (disease.contains("heart") || disease.contains("chest")) {
                if (spec.contains("cardio")) {
                    addDoctor(d);
                }
            }

            // 👂 ENT
            else if (disease.contains("ear") || disease.contains("nose")
                    || disease.contains("throat") || disease.contains("cough")) {
                if (spec.contains("ent")) {
                    addDoctor(d);
                }
            }

            // 🦴 BACK / SPINE
            else if (disease.contains("back") || disease.contains("spine")) {
                if (spec.contains("ortho") || spec.contains("neuro")) {
                    addDoctor(d);
                }
            }

            // 🤒 GENERAL
            else {
                if (spec.contains("general")) {
                    addDoctor(d);
                }
            }
        }

        if (doctorList.isEmpty()) {
            doctorBox.addItem("No suitable doctor available");
        }
    }

    private void addDoctor(Doctor d) {
        doctorList.add(d);
        doctorBox.addItem(d.getName() + " (" + d.getSpecialization() + ")");
    }
}
