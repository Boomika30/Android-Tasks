package com.patientdetails;
  
import java.sql.Date; 
import java.util.ArrayList; 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;
  
@Service 
public class PatientDetailsService {
	@Autowired 
	private PatientDetailsRepository patientDetailsRepository;
	
	public PatientResponse getPatientDetails(String keyword, int offset, int limit){
		List<Object[]> details; 
		List<PatientDetails> patientDetailsList = new ArrayList<PatientDetails>();
		
		if (keyword == null) {
			details = patientDetailsRepository.viewPatientDetails(null, offset, limit);
		}else {
			details = patientDetailsRepository.viewPatientDetails(keyword, offset, limit);
		}
		
		for (Object[] patientDetails : details) { 
			int patientID = (int) patientDetails[0]; 
			String patientName = (String) patientDetails[1]; 
			int patientAge = (int) patientDetails[2]; 
			String gender = (String) patientDetails[3]; 
			Date admittedDate = (Date) patientDetails[4]; 
			String admittedReason = (String) patientDetails[5]; 
			String attenderName = (String)patientDetails[6]; 
			String doctorName = (String) patientDetails[7]; 
			String hospitalName = (String) patientDetails[8]; 
			String patientStatus = (String)patientDetails[9];
			
			patientDetailsList.add(new PatientDetails(patientID, patientName, patientAge, 
					gender, admittedDate, admittedReason, attenderName, doctorName, hospitalName, patientStatus));
			
		} 
		return new PatientResponse(patientDetailsList); 
	} 
	
	public void updatePatientDetails(PatientDetails patientDetails) {
		patientDetailsRepository.updatePatientDetails(patientDetails.getPatientID(), patientDetails.getPatientName(), patientDetails.getPatientAge(), 
				patientDetails.getGender(), patientDetails.getAdmittedDate(), patientDetails.getAdmittedReason(), patientDetails.getAttenderName(), 
				patientDetails.getDoctorName(), patientDetails.getHospitalName(), patientDetails.getPatientStatus());
	}
}
 