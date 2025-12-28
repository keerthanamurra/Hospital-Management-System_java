package service;

import db.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class HistoryService {

    public ArrayList<String[]> getAppointments(int patientId) {
        ArrayList<String[]> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT d.name, a.date, a.time " +
                     "FROM appointment a JOIN doctor d " +
                     "ON a.doctor_id=d.doctor_id WHERE a.patient_id=?")) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("name"),
                        rs.getString("date"),
                        rs.getString("time")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<String[]> getPrescriptions(int patientId) {
        ArrayList<String[]> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT diagnosis, medicines, date FROM prescription WHERE patient_id=?")) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("diagnosis"),
                        rs.getString("medicines"),
                        rs.getString("date")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public ArrayList<String[]> getBills(int patientId) {
        ArrayList<String[]> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     "SELECT doctor_fee, test_fee, total_amount, date FROM billing WHERE patient_id=?")) {

            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(new String[]{
                        rs.getString("doctor_fee"),
                        rs.getString("test_fee"),
                        rs.getString("total_amount"),
                        rs.getString("date")
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
