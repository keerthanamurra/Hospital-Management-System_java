package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:sqlite:hospital.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            Connection con = DriverManager.getConnection(URL);
            Statement st = con.createStatement();

            st.execute("""
                CREATE TABLE IF NOT EXISTS patient (
                    patient_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER NOT NULL,
                    gender TEXT NOT NULL,
                    disease TEXT NOT NULL
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS doctor (
                    doctor_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    specialization TEXT NOT NULL,
                    consultation_fee REAL NOT NULL
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS appointment (
                    appointment_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor_id INTEGER,
                    date TEXT,
                    time TEXT,
                    FOREIGN KEY(patient_id) REFERENCES patient(patient_id),
                    FOREIGN KEY(doctor_id) REFERENCES doctor(doctor_id)
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS prescription (
                    prescription_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor_id INTEGER,
                    diagnosis TEXT,
                    medicines TEXT,
                    notes TEXT,
                    date TEXT,
                    FOREIGN KEY(patient_id) REFERENCES patient(patient_id),
                    FOREIGN KEY(doctor_id) REFERENCES doctor(doctor_id)
                )
            """);

            st.execute("""
                CREATE TABLE IF NOT EXISTS billing (
                    bill_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor_fee REAL,
                    test_fee REAL,
                    total_amount REAL,
                    date TEXT,
                    FOREIGN KEY(patient_id) REFERENCES patient(patient_id)
                )
            """);

            st.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL);
    }
}
