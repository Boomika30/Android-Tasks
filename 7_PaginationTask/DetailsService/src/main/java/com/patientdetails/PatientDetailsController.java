package com.patientdetails;
  
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam; 
import org.springframework.web.bind.annotation.RestController;
  
@RestController 
public class PatientDetailsController {
	@Autowired 
	private PatientDetailsService patientDetailsService;
	
	@GetMapping("/getPatientsDetails") 
	public ResponseEntity<PatientResponse> getPatientDetails(@RequestParam("offset") int offset, @RequestParam("limit") int limit, @RequestParam(value = "keyword", required = false) String keyword){
		if (keyword == null || keyword.trim().isEmpty()) {
			keyword = null;
		}
		PatientResponse response = patientDetailsService.getPatientDetails(keyword, offset, limit); 
		return new ResponseEntity<PatientResponse>(response, HttpStatus.OK);
	} 
	
	@PutMapping("/updatePatientDetails")
	public ResponseEntity<String> updateDetails(@RequestBody PatientDetails patientDetails){
		patientDetailsService.updatePatientDetails(patientDetails);
		return ResponseEntity.status(HttpStatus.OK).body(patientDetails.getPatientName() + " Details are Updated");
	}
	
}
 