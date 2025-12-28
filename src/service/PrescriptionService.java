package service;

import db.DBConnection;
import model.Prescription;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PrescriptionService {

    public void addPrescription(Prescription p) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO prescription(patient_id,doctor_id,diagnosis,medicines,notes,date) VALUES (?,?,?,?,?,?)")) {

            ps.setInt(1, p.getPatientId());
            ps.setInt(2, p.getDoctorId());
            ps.setString(3, p.getDiagnosis());
            ps.setString(4, p.getMedicines());
            ps.setString(5, p.getNotes());
            ps.setString(6, p.getDate());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
