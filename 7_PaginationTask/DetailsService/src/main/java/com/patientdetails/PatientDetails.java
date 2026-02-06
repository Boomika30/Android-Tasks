package com.patientdetails;

import java.sql.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "TableMaster")
public class PatientDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PatientID")
	@JsonProperty("patientID")
	private int patientID;
	
	@JsonProperty("patientName")
	@Column(name = "PatientName")
	private String patientName;
	
	@JsonProperty("patientAge")
	@Column(name = "PatientAge")
	private int patientAge;
	
	@JsonProperty("gender")
	@Column(name = "Gender")
	private String gender;
	
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	@JsonProperty("admittedDate")
	@Column(name = "AdmittedDate")
	private Date admittedDate;
	
	@JsonProperty("admittedReason")
	@Column(name = "AdmittedReason")
	private String admittedReason;
	
	@JsonProperty("attenderName")
	@Column(name = "AttenderName")
	private String attenderName;
	
	@JsonProperty("doctorName")
	@Column(name = "DoctorName")
	private String doctorName;
	
	@JsonProperty("hospitalName")
	@Column(name = "HospitalName")
	private String hospitalName;
	
	@JsonProperty("patientStatus")
	@Column(name = "PatientStatus")
	private String patientStatus;
	
	public PatientDetails() {
		
	}
	
	public PatientDetails(int patientID, String patientName, int patientAge, String gender, Date admittedDate, String admittedReason, String attenderName,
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

	public int getPatientID() {
		return patientID;
	}

	public void setPatientID(int patientID) {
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

	public Date getAdmittedDate() {
		return admittedDate;
	}

	public void setAdmittedDate(Date admittedDate) {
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
}
