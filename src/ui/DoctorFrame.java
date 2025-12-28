package ui;

import model.Doctor;
import service.DoctorService;

import javax.swing.*;
import java.awt.*;

public class DoctorFrame extends JFrame {

    public DoctorFrame() {
        setTitle("Doctor Management");
        setSize(400,300);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(4,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField name = new JTextField();
        JTextField spec = new JTextField();
        JTextField fee = new JTextField();

        JButton add = new JButton("Add Doctor");

        add.addActionListener(e -> {
            new DoctorService().addDoctor(
                new Doctor(
                    name.getText(),
                    spec.getText(),
                    Double.parseDouble(fee.getText())
                )
            );
            JOptionPane.showMessageDialog(this,"Doctor Added");
            dispose();
        });

        p.add(new JLabel("Name"));
        p.add(name);
        p.add(new JLabel("Specialization"));
        p.add(spec);
        p.add(new JLabel("Consultation Fee"));
        p.add(fee);
        p.add(new JLabel());
        p.add(add);

        add(p);
        setVisible(true);
    }
}
