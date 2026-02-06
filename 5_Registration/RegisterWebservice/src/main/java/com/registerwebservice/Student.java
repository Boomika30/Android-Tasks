package com.registerwebservice;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Student_Registration")
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "StudentID")
	private int studentId;
	
	@JsonProperty("imageData")
	@Column(name = "StudentPhoto")
	private byte[] image;
	
	@JsonProperty("firstName")
	@Column(name = "FirstName")
	private String firstName;

	@JsonProperty("lastName")
	@Column(name = "LastName")
	private String lastName;
	
	@JsonProperty("email")
	@Column(name = "EmailID")
	private String email;
	
	@JsonProperty("phone")
	@Column(name = "MobileNumber")
	private long mobile;
	
	@JsonProperty("dob")
	@Column(name = "DateOfBirth")
	private String dob;
	
	@JsonProperty("gender")
	@Column(name = "Gender")
	private String gender;
	
	@JsonProperty("college")
	@Column(name = "CollegeName")
	private String collegeName;
	
	@JsonProperty("degree")
	@Column(name = "Degree")
	private String degree;
	
	@JsonProperty("address")
	@Column(name = "StudentAddress")
	private String address;
	
	@JsonProperty("lightData")
	@Column(name = "BrightnessAdjusted")
	private float brightness;
	
	@JsonProperty("proximityData")
	@Column(name = "ObjectDistance")
	private float distance;
	
	@JsonProperty("accelerometerData")
	@Column(name = "DeviceMotion")
	private float motion;
	
	@JsonProperty("latitudeData")
	@Column(name = "Latitude")
	private float latitude;
	
	@JsonProperty("longitudeData")
	@Column(name = "Longitude")
	private float longitude;
	
	@JsonProperty("temperatureData")
	@Column(name = "DeviceTemperature")
	private float temperature;
	
	public Student() {
		
	}

	public Student(String first_name, String last_name, String dob, String gender, String email, long mobile, String address,
			 String collegeName, String degree, byte[] image, float brightness, float distance, float motion, float latitude, float longitude, float temperature) {
		this.firstName = first_name;
		this.lastName = last_name;
		this.dob = dob;
		this.gender = gender;
		this.email = email;
		this.mobile = mobile;
		this.address = address;
		this.collegeName = collegeName;
		this.degree = degree;
		this.image = image;
		this.brightness = brightness;
		this.distance = distance;
		this.motion = motion;
		this.latitude = latitude;
		this.longitude = longitude;
		this.temperature = temperature;
	}

	public int getStudentId() {
		return studentId;
	}

	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public long getMobile() {
		return mobile;
	}

	public void setMobile(long mobile) {
		this.mobile = mobile;
	}

	public String getDob() {
		return dob;
	}

	public void setDob(String dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public float getBrightness() {
		return brightness;
	}

	public void setBrightness(float brightness) {
		this.brightness = brightness;
	}

	public float getDistance() {
		return distance;
	}

	public void setDistance(float distance) {
		this.distance = distance;
	}

	public float getMotion() {
		return motion;
	}

	public void setMotion(float motion) {
		this.motion = motion;
	}

	public float getLatitude() {
		return latitude;
	}

	public void setLatitude(float latitude) {
		this.latitude = latitude;
	}

	public float getLongitude() {
		return longitude;
	}

	public void setLongitude(float longitude) {
		this.longitude = longitude;
	}

	public float getTemperature() {
		return temperature;
	}

	public void setTemperature(float temperature) {
		this.temperature = temperature;
	}
}
