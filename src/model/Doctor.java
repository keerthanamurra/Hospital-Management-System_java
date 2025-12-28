package model;

public class Doctor {
    private int id;
    private String name;
    private String specialization;
    private double fee;

    public Doctor(int id, String name, String specialization, double fee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
    }

    public Doctor(String name, String specialization, double fee) {
        this.name = name;
        this.specialization = specialization;
        this.fee = fee;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public double getFee() { return fee; }
}
