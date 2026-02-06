package com.registerwebservice;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
	
	// email validation
	@Procedure(procedureName = "Sp_EmailValidate")
	String validateEmail(
			@Param("emailid") String emailId);
	
	// insert student registration
	@Procedure(procedureName = "Sp_StudentEntry")
	void insertStudentData(
			@Param("fname") String fname,
			@Param("lname") String lname,
			@Param("dob") String dob,
			@Param("gender") String gender,
			@Param("email") String email,
			@Param("phno") long phone,
			@Param("add") String address,
			@Param("clgname") String institute,
			@Param("degree") String course,
			@Param("photo") byte[] photo,
			@Param("brightness") float brightness,
			@Param("distance") float distance,
			@Param("devmotion") float deviceMotion,
			@Param("lat") float latitude,
			@Param("long") float longitude,
			@Param("temp") float temperature);
}
