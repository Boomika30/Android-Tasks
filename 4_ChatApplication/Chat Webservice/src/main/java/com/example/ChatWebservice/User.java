package com.example.ChatWebservice;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Registration")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RegisterID")
    private int userId;

    @JsonProperty("username")
    @Column(name = "Username")
    private String username;

    @JsonProperty("phoneNumber")
    @Column(name = "PhoneNo")
    private Long userPhone;

    @JsonProperty("password")
    @Column(name = "Passwords")
    private String password;


    public User(){
    }

    public User(String username, Long userPhone, String password, String confirmPassword){
        this.username = username;
        this.userPhone = userPhone;
        this.password = password;
    }

    public User(String username, Long userPhone, String password){
        this.username = username;
        this.userPhone = userPhone;
        this.password = password;
    }

    public User(String password, Long userPhone){
        this.password = password;
        this.userPhone = userPhone;
    }

    public User(Long userPhone){
        this.userPhone = userPhone;
    }

    public User(String username){
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Long getUserPhone() {
        return userPhone;
    }

    public void setUserPhone(Long userPhone) {
        this.userPhone = userPhone;
    }
}
