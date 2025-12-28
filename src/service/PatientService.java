package service;

import db.DBConnection;
import model.Patient;

import java.sql.*;
import java.util.ArrayList;

public class PatientService {

    public void addPatient(Patient p) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO patient(name,age,gender,disease) VALUES (?,?,?,?)")) {

            ps.setString(1, p.getName());
            ps.setInt(2, p.getAge());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getDisease());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deletePatient(int patientId) {
    try (Connection con = DBConnection.getConnection()) {

        // delete dependent records first
        con.createStatement().executeUpdate(
                "DELETE FROM appointment WHERE patient_id=" + patientId);
        con.createStatement().executeUpdate(
                "DELETE FROM prescription WHERE patient_id=" + patientId);
        con.createStatement().executeUpdate(
                "DELETE FROM billing WHERE patient_id=" + patientId);

        // delete patient
        con.createStatement().executeUpdate(
                "DELETE FROM patient WHERE patient_id=" + patientId);

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public ArrayList<Patient> getAllPatients() {
        ArrayList<Patient> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             ResultSet rs = con.createStatement().executeQuery("SELECT * FROM patient")) {

            while (rs.next()) {
                list.add(new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("disease")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Patient getPatientById(int id) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT * FROM patient WHERE patient_id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("disease")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
