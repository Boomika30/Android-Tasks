package com.registerwebservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
	@Autowired
	private StudentService studentService;
	
	@PostMapping("/insert")
	public ResponseEntity<String> insertStudentData(@RequestBody Student student){
		if (student.getFirstName().isEmpty()|| student.getEmail().isEmpty() || student.getMobile() == 0 || student.getCollegeName().isEmpty() || 
				student.getDegree().isEmpty() || student.getAddress().isEmpty() || student.getDob().isEmpty()) {
			return ResponseEntity.status(403).body("Empty fields. Please enter the required details");
		}else if (!student.getFirstName().matches("^[A-Z][A-Za-z]+$")) {
			return ResponseEntity.status(404).body("Check your Name. First letter of your name should be in uppercase.");
		}else if (!student.getEmail().matches("^[A-Za-z0-9]+@[A-Z a-z0-9]+.[A-Z a-z0-9]{2,3}$")) {
			return ResponseEntity.status(405).body("Check your Email. Your mail should contain @ and . characters.");
		}else if (!String.valueOf(student.getMobile()).matches("^[6-9][0-9]{9}$")) {
			return ResponseEntity.status(406).body("Check your Phone. Your number should contain 10 digits and should starts with 6-9");
		}else {
			studentService.insertStudent(student);
			return ResponseEntity.status(HttpStatus.CREATED).body("Registered Successfully");
		}
	}
	
	// for checking purpose
	@GetMapping("/messages")
    public ResponseEntity<String> getMessage(){
        String message = "Reached Successfully....";
        return new ResponseEntity<>(message, HttpStatus.OK);
    }
}
