package com.example.registrationapp;

import android.graphics.Bitmap;
import java.util.ArrayList;

public class Employee {
    private String empID;
    private String name;
    private String email;
    private long phone;
    private String dateOfBirth;
    private int age;
    private String qualification;
    private String bloodGroup;
    private String address;
    private String designation;

    public Employee(){

    }

    public Employee(String name, String email, int age, String qualification, String bloodGroup, long phone, String id, String address, String dob, String designation){
        this.name = name;
        this.email = email;
        this.age = age;
        this.qualification = qualification;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
        this.empID = id;
        this.address = address;
        this.dateOfBirth = dob;
        this.designation = designation;
    }

    public String getEmpID() {
        return empID;
    }

    public String getName() {
        return name;
    }


    public String getEmail() {
        return email;
    }

    public long getPhone() {
        return phone;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public int getAge() {
        return age;
    }

    public String getQualification() {
        return qualification;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getAddress() {
        return address;
    }

    public String getDesignation() {
        return designation;
    }

    interface EmployeeCallback{
        void onSuccess(ArrayList<Employee> employeeList, String response);
        void onFailure(String response);
    }
}
