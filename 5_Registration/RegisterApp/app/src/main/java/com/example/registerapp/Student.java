package com.example.registerapp;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Student {
    private byte[] image;
    private String firstName;
    private String lastName;
    private String email;
    private long mobile;
    private String collegeName;
    private String degree;
    private String dob;
    private String gender;
    private String address;
    private float lightData;
    private float proximityData;
    private float accelerometerData;
    private double latitude;
    private double longitude;
    private float temp;
    ExecutorService executor = Executors.newCachedThreadPool();

    public interface UserCallback{
        void onSuccess(String response);
        void onFailure(String response);
    }

    public Student(){

    }

    public Student(String first_name, String last_name, String dob, String gender, String email, long mobile, String address,
                   String collegeName, String degree, byte[] image, float brightness, float distance, float motion, double latitude, double longitude, float temperature) {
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
        this.lightData = brightness;
        this.proximityData = distance;
        this.accelerometerData = motion;
        this.latitude = latitude;
        this.longitude = longitude;
        this.temp = temperature;
    }

    public float getAccelerometerData() {
        return accelerometerData;
    }

    public void setAccelerometerData(float accelerometerData) {
        this.accelerometerData = accelerometerData;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ExecutorService getExecutor() {
        return executor;
    }

    public void setExecutor(ExecutorService executor) {
        this.executor = executor;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(float latitude) {
        this.latitude = latitude;
    }

    public float getLightData() {
        return lightData;
    }

    public void setLightData(float lightData) {
        this.lightData = lightData;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(float longitude) {
        this.longitude = longitude;
    }

    public long getMobile() {
        return mobile;
    }

    public void setMobile(long mobile) {
        this.mobile = mobile;
    }

    public float getProximityData() {
        return proximityData;
    }

    public void setProximityData(float proximityData) {
        this.proximityData = proximityData;
    }

    public float getTemp() {
        return temp;
    }

    public void setTemp(float temp) {
        this.temp = temp;
    }
}
