package ui;

import model.Patient;
import service.PatientService;
import service.HistoryService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PatientHistoryFrame extends JFrame {

    private JComboBox<String> patientBox;
    private ArrayList<Patient> patientList;

    public PatientHistoryFrame() {

        setTitle("Patient History");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Patient History", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        patientBox = new JComboBox<>();
        loadPatients();

        JButton loadBtn = new JButton("Load History");

        JPanel top = new JPanel();
        top.add(new JLabel("Select Patient:"));
        top.add(patientBox);
        top.add(loadBtn);

        add(top, BorderLayout.BEFORE_FIRST_LINE);

        JTabbedPane tabs = new JTabbedPane();

        JTable apptTable = new JTable();
        JTable presTable = new JTable();
        JTable billTable = new JTable();

        tabs.add("Appointments", new JScrollPane(apptTable));
        tabs.add("Prescriptions", new JScrollPane(presTable));
        tabs.add("Billing", new JScrollPane(billTable));

        add(tabs, BorderLayout.CENTER);

        loadBtn.addActionListener(e -> {
            int index = patientBox.getSelectedIndex();
            int pid = patientList.get(index).getId();

            HistoryService hs = new HistoryService();

            apptTable.setModel(new javax.swing.table.DefaultTableModel(
                    hs.getAppointments(pid).toArray(new String[0][]),
                    new String[]{"Doctor", "Date", "Time"}
            ));

            presTable.setModel(new javax.swing.table.DefaultTableModel(
                    hs.getPrescriptions(pid).toArray(new String[0][]),
                    new String[]{"Diagnosis", "Medicines", "Date"}
            ));

            billTable.setModel(new javax.swing.table.DefaultTableModel(
                    hs.getBills(pid).toArray(new String[0][]),
                    new String[]{"Doctor Fee", "Test Fee", "Total", "Date"}
            ));
        });

        setVisible(true);
    }

    private void loadPatients() {
        patientList = new PatientService().getAllPatients();
        for (Patient p : patientList) {
            patientBox.addItem(p.getId() + " - " + p.getName());
        }
    }
}
