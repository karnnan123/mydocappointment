package com.bookmyservice.dto;

import java.time.LocalDateTime;

public class AppointmentRequest {
    private String patientName;
    private String patientPlace;
    private String patientAddress;
    private String patientGender;
    private String patientEmail;
    private String doctorName;
    private LocalDateTime appointmentDateTime;
    
    // Constructors
    public AppointmentRequest() {}
    
    // Getters and Setters
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    
    public String getPatientPlace() { return patientPlace; }
    public void setPatientPlace(String patientPlace) { this.patientPlace = patientPlace; }
    
    public String getPatientAddress() { return patientAddress; }
    public void setPatientAddress(String patientAddress) { this.patientAddress = patientAddress; }
    
    public String getPatientGender() { return patientGender; }
    public void setPatientGender(String patientGender) { this.patientGender = patientGender; }
    
    public String getPatientEmail() { return patientEmail; }
    public void setPatientEmail(String patientEmail) { this.patientEmail = patientEmail; }
    
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    
    public LocalDateTime getAppointmentDateTime() { return appointmentDateTime; }
    public void setAppointmentDateTime(LocalDateTime appointmentDateTime) { this.appointmentDateTime = appointmentDateTime; }
}