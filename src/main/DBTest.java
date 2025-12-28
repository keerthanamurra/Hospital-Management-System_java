package main;

import java.sql.Connection;
import java.sql.Statement;
import db.DBConnection;

public class DBTest {

    public static void main(String[] args) {

        Connection con = null;
        Statement st = null;

        try {
            con = DBConnection.getConnection();
            st = con.createStatement();

            // PATIENT TABLE
            st.execute(
                "CREATE TABLE IF NOT EXISTS patient (" +
                "patient_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "age INTEGER NOT NULL," +
                "gender TEXT NOT NULL" +
                ")"
            );

            // DOCTOR TABLE
            st.execute(
                "CREATE TABLE IF NOT EXISTS doctor (" +
                "doctor_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "disease TEXT NOT NULL" +
                ")"
            );

            // APPOINTMENT TABLE
            st.execute(
                "CREATE TABLE IF NOT EXISTS appointment (" +
                "appointment_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "patient_id INTEGER NOT NULL," +
                "disease TEXT NOT NULL," +
                "doctor_name TEXT NOT NULL," +
                "appointment_date TEXT NOT NULL" +
                ")"
            );

            // INSERT DEFAULT DOCTORS (ONLY ONCE)
            st.execute(
                "INSERT OR IGNORE INTO doctor (doctor_id, name, disease) VALUES " +
                "(1, 'Dr. Arun', 'Cardiology')," +
                "(2, 'Dr. Meera', 'Cardiology')," +
                "(3, 'Dr. Ramesh', 'Orthopedic')," +
                "(4, 'Dr. Anitha', 'Dermatology')," +
                "(5, 'Dr. Kiran', 'Neurology')"
            );

            System.out.println("Database and tables created successfully.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
