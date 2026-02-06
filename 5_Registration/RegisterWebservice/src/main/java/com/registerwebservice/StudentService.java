package com.registerwebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	public void insertStudent(Student student) {
		String emailId = studentRepository.validateEmail(student.getEmail());
		
		if (emailId == null) {
			studentRepository.insertStudentData(student.getFirstName(), student.getLastName(), student.getDob(), student.getGender(), student.getEmail(), student.getMobile(), student.getAddress(), student.getCollegeName(),
					student.getDegree(), student.getImage(), student.getBrightness(), student.getDistance(), student.getMotion(), student.getLatitude(), student.getLongitude(), student.getTemperature());
			
		}
	}
}
