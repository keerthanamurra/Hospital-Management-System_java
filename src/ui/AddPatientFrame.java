package ui;

import model.Patient;
import service.PatientService;

import javax.swing.*;
import java.awt.*;

public class AddPatientFrame extends JFrame {

    public AddPatientFrame() {
        setTitle("Add Patient");
        setSize(350,300);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(5,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField name = new JTextField();
        JTextField age = new JTextField();
        JComboBox<String> gender = new JComboBox<>(new String[]{"Male","Female","Other"});
        JTextField disease = new JTextField();

        JButton save = new JButton("Save");

        save.addActionListener(e -> {
            new PatientService().addPatient(
                new Patient(
                    name.getText(),
                    Integer.parseInt(age.getText()),
                    gender.getSelectedItem().toString(),
                    disease.getText()
                )
            );
            JOptionPane.showMessageDialog(this,"Patient Added");
            dispose();
        });

        p.add(new JLabel("Name"));
        p.add(name);
        p.add(new JLabel("Age"));
        p.add(age);
        p.add(new JLabel("Gender"));
        p.add(gender);
        p.add(new JLabel("Disease"));
        p.add(disease);
        p.add(new JLabel());
        p.add(save);

        add(p);
        setVisible(true);
    }
}
