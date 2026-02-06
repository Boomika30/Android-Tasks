package com.patientdetails;
  
import java.sql.Date;
import java.util.List; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query; 
import org.springframework.data.repository.query.Param; 
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
  
@Repository 
public interface PatientDetailsRepository extends JpaRepository<PatientDetails, Long>{
	
	@Query(value = "SELECT PatientID, PatientName, PatientAge, Gender, AdmittedDate, AdmittedReason, AttenderName, DoctorName, HospitalName, PatientStatus FROM TableMaster"
			+ " WHERE (:keyword IS NULL OR PatientName LIKE %:keyword%) ORDER BY PatientID OFFSET :offset ROWS FETCH NEXT :limit ROWS ONLY", nativeQuery = true) 
    List<Object[]> viewPatientDetails(@Param("keyword") String keyword, @Param("offset") int offset, @Param("limit") int limit);
    
    
    @Transactional
    @Modifying
    @Query(value = "UPDATE TableMaster SET PatientName = :patientName, PatientAge = :patientAge, Gender = :gender, AdmittedDate = :admittedDate, AdmittedReason = :admittedReason,"
    		+ "AttenderName = :attenderName, DoctorName = :doctorName, HospitalName = :hospitalName, PatientStatus = :patientStatus WHERE PatientID = :patientID", nativeQuery = true)
    void updatePatientDetails(@Param("patientID")int patientID, @Param("patientName") String patientName, @Param("patientAge") int patientAge, 
    		@Param("gender") String gender, @Param("admittedDate") Date admittedDate, @Param("admittedReason") String admittedReason, 
    		@Param("attenderName") String attenderName, @Param("doctorName") String doctorName, @Param("hospitalName") String hospitalName, @Param("patientStatus") String patientStatus);
  
}
 
 