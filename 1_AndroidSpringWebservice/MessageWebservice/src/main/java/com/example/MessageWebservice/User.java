package com.example.MessageWebservice;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "signup")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "signup_id")
    private Long userId;

    @Column(name = "user_names")
    private String username;

    @Column(name = "email_id")
    private String email;

    @JsonProperty("phoneNumber")
    @Column(name = "phone_number")
    private Long userPhone;

    @Column(name = "pass_word")
    private String password;

    @Column(name = "confirm_password")
    private String confirmPassword;

    public User(){
    }

    public User(String username, String email, Long userPhone, String password, String confirmPassword){
        this.username = username;
        this.email = email;
        this.userPhone = userPhone;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public User( String email, String password, Long userPhone){
        this.email = email;
        this.password = password;
        this.userPhone = userPhone;
    }

    public User(Long userPhone, String email){
        this.userPhone = userPhone;
        this.email = email;
    }

    public User(String email, String username){
        this.email = email;
        this.username = username;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
