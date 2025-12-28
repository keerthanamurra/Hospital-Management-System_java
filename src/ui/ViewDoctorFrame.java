package ui;

import model.Doctor;
import service.DoctorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewDoctorFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewDoctorFrame() {

        setTitle("View Doctors");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Doctors List", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        String[] cols = {"Doctor ID", "Name", "Specialization", "Fee"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        loadDoctors();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton deleteBtn = new JButton("Delete Selected Doctor");
        deleteBtn.setBackground(Color.RED);
        deleteBtn.setForeground(Color.WHITE);

        deleteBtn.addActionListener(e -> deleteDoctor());

        JPanel bottom = new JPanel();
        bottom.add(deleteBtn);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadDoctors() {
        model.setRowCount(0);
        List<Doctor> list = new DoctorService().getAllDoctors();
        for (Doctor d : list) {
            model.addRow(new Object[]{
                    d.getId(), d.getName(),
                    d.getSpecialization(), d.getFee()
            });
        }
    }

    private void deleteDoctor() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a doctor first");
            return;
        }

        int doctorId = (int) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this doctor and related records?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            new DoctorService().deleteDoctor(doctorId);
            loadDoctors();
            JOptionPane.showMessageDialog(this, "Doctor deleted successfully");
        }
    }
}
