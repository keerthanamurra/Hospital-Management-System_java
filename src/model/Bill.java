package model;

public class Bill {
    private int patientId;
    private double doctorFee;
    private double testFee;
    private double total;
    private String date;

    public Bill(int patientId, double doctorFee, double testFee, double total, String date) {
        this.patientId = patientId;
        this.doctorFee = doctorFee;
        this.testFee = testFee;
        this.total = total;
        this.date = date;
    }

    public int getPatientId() { return patientId; }
    public double getDoctorFee() { return doctorFee; }
    public double getTestFee() { return testFee; }
    public double getTotal() { return total; }
    public String getDate() { return date; }
}
