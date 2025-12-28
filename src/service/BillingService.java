package service;

import db.DBConnection;
import model.Bill;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BillingService {

    // Fetch latest medicine price for patient
    public double getLatestMedicinePrice(int patientId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT notes FROM prescription WHERE patient_id=? ORDER BY prescription_id DESC LIMIT 1")) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String priceText = rs.getString("notes"); // stored as "₹ 40" or "Manual"
                if (priceText != null && priceText.matches(".*\\d+.*")) {
                    return Double.parseDouble(priceText.replaceAll("[^0-9]", ""));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    // Fetch doctor fee from latest appointment
    public double getDoctorFee(int patientId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT d.consultation_fee " +
                     "FROM appointment a JOIN doctor d " +
                     "ON a.doctor_id = d.doctor_id " +
                     "WHERE a.patient_id=? " +
                     "ORDER BY a.appointment_id DESC LIMIT 1")) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("consultation_fee");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public void addBill(Bill b) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO billing(patient_id,doctor_fee,test_fee,total_amount,date) VALUES (?,?,?,?,?)")) {

            ps.setInt(1, b.getPatientId());
            ps.setDouble(2, b.getDoctorFee());
            ps.setDouble(3, b.getTestFee());
            ps.setDouble(4, b.getTotal());
            ps.setString(5, b.getDate());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
