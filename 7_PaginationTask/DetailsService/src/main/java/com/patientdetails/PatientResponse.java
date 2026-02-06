package com.patientdetails;

import java.util.List;

public class PatientResponse {
	private List<PatientDetails> patientDetails;
	
	public PatientResponse() {
		
	}
	
	public PatientResponse(List<PatientDetails> patientDetails) {
		this.patientDetails = patientDetails;
	}
	
	public List<PatientDetails> getPatientDetails() {
		return patientDetails;
	}
	public void setPatientDetails(List<PatientDetails> patientDetails) {
		this.patientDetails = patientDetails;
	}
}
