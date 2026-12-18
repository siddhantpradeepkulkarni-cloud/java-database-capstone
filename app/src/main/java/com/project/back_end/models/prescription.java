package com.project.back_end.models;

public class Prescription {
    private int prescriptionId;
    private int appointmentId;
    private String medicine;
    private String dosage;
    private String notes;

    public Prescription() {}

    public Prescription(int prescriptionId, int appointmentId, String medicine, String dosage, String notes) {
        this.prescriptionId = prescriptionId;
        this.appointmentId = appointmentId;
        this.medicine = medicine;
        this.dosage = dosage;
        this.notes = notes;
    }

    public int getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(int prescriptionId) { this.prescriptionId = prescriptionId; }

    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }

    public String getMedicine() { return medicine; }
    public void setMedicine(String medicine) { this.medicine = medicine; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
