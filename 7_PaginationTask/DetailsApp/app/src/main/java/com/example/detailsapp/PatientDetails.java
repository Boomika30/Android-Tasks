package com.example.detailsapp;

import java.util.ArrayList;

public class PatientDetails {
    private String patientID;
    private String patientName;
    private int patientAge;
    private String gender;
    private String admittedDate;
    private String admittedReason;
    private String attenderName;
    private String doctorName;
    private String hospitalName;
    private String patientStatus;

    public PatientDetails(){

    }

    public PatientDetails(String patientID, String patientName, int patientAge, String gender, String admittedDate, String admittedReason, String attenderName,
                          String doctorName, String hospitalName, String patientStatus){
        this.patientID = patientID;
        this.patientName = patientName;
        this.patientAge = patientAge;
        this.gender = gender;
        this.admittedDate = admittedDate;
        this.admittedReason = admittedReason;
        this.attenderName = attenderName;
        this.doctorName = doctorName;
        this.hospitalName = hospitalName;
        this.patientStatus = patientStatus;
    }

    public PatientDetails(String patientName, String admittedReason){
        this.patientName = patientName;
        this.admittedReason = admittedReason;
    }

    public String getPatientID() {
        return patientID;
    }

    public void setPatientID(String patientID) {
        this.patientID = patientID;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(int patientAge) {
        this.patientAge = patientAge;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAdmittedDate() {
        return admittedDate;
    }

    public void setAdmittedDate(String admittedDate) {
        this.admittedDate = admittedDate;
    }

    public String getAdmittedReason() {
        return admittedReason;
    }

    public void setAdmittedReason(String admittedReason) {
        this.admittedReason = admittedReason;
    }

    public String getAttenderName() {
        return attenderName;
    }

    public void setAttenderName(String attenderName) {
        this.attenderName = attenderName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getPatientStatus() {
        return patientStatus;
    }

    public void setPatientStatus(String patientStatus) {
        this.patientStatus = patientStatus;
    }

    public interface PatientCallback{
        void onSuccess(ArrayList<PatientDetails> patientDetails);
        void onFailure(String response);
    }

    public interface Callback{
        void onSuccess(String response);
        void onFailure(String response);
    }
}
