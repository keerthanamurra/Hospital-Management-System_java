package model;

public class Prescription {
    private int patientId;
    private int doctorId;
    private String diagnosis;
    private String medicines;
    private String notes;
    private String date;

    public Prescription(int patientId, int doctorId, String diagnosis,
                         String medicines, String notes, String date) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.diagnosis = diagnosis;
        this.medicines = medicines;
        this.notes = notes;
        this.date = date;
    }

    public int getPatientId() { return patientId; }
    public int getDoctorId() { return doctorId; }
    public String getDiagnosis() { return diagnosis; }
    public String getMedicines() { return medicines; }
    public String getNotes() { return notes; }
    public String getDate() { return date; }
}
