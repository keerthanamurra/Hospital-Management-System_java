package service;

import db.DBConnection;
import model.Doctor;

import java.sql.*;
import java.util.ArrayList;

public class DoctorService {

    public void addDoctor(Doctor d) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO doctor(name,specialization,consultation_fee) VALUES (?,?,?)")) {

            ps.setString(1, d.getName());
            ps.setString(2, d.getSpecialization());
            ps.setDouble(3, d.getFee());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void deleteDoctor(int doctorId) {
    try (Connection con = DBConnection.getConnection()) {

        con.createStatement().executeUpdate(
                "DELETE FROM appointment WHERE doctor_id=" + doctorId);
        con.createStatement().executeUpdate(
                "DELETE FROM prescription WHERE doctor_id=" + doctorId);

        con.createStatement().executeUpdate(
                "DELETE FROM doctor WHERE doctor_id=" + doctorId);

    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public ArrayList<Doctor> getAllDoctors() {
        ArrayList<Doctor> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             ResultSet rs = con.createStatement().executeQuery("SELECT * FROM doctor")) {

            while (rs.next()) {
                list.add(new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("name"),
                        rs.getString("specialization"),
                        rs.getDouble("consultation_fee")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
