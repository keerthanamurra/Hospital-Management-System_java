package ui;

import model.Patient;
import service.PatientService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewPatientFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public ViewPatientFrame() {

        setTitle("View Patients");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Patient List", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        String[] cols = {"Patient ID", "Name", "Age", "Gender", "Disease"};
        model = new DefaultTableModel(cols, 0);
        table = new JTable(model);
        loadPatients();

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton deleteBtn = new JButton("Delete Selected Patient");
        deleteBtn.setBackground(Color.RED);
        deleteBtn.setForeground(Color.WHITE);

        deleteBtn.addActionListener(e -> deletePatient());

        JPanel bottom = new JPanel();
        bottom.add(deleteBtn);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void loadPatients() {
        model.setRowCount(0);
        List<Patient> list = new PatientService().getAllPatients();
        for (Patient p : list) {
            model.addRow(new Object[]{
                    p.getId(), p.getName(), p.getAge(),
                    p.getGender(), p.getDisease()
            });
        }
    }

    private void deletePatient() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a patient first");
            return;
        }

        int patientId = (int) model.getValueAt(row, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this patient and ALL related records?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            new PatientService().deletePatient(patientId);
            loadPatients();
            JOptionPane.showMessageDialog(this, "Patient deleted successfully");
        }
    }
}
