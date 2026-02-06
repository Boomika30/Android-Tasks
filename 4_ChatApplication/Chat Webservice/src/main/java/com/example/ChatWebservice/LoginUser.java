package com.example.ChatWebservice;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Logins")
public class LoginUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "LoginID")
    private int loginId;

    @Column(name = "RegisterID")
    int regId;

    @Column(name = "LoggedInDT")
    Long logInDT;

    @Column(name = "LoggedOutDT")
    Long logoutDT;

    String username;
    String password;

    public LoginUser(){
    }

    public LoginUser(Long logInDT, int loginId, Long logoutDT, int regId) {
        this.logInDT = logInDT;
        this.loginId = loginId;
        this.logoutDT = logoutDT;
        this.regId = regId;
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

    public Long getLogInDT() {
        return logInDT;
    }

    public void setLogInDT(Long logInDT) {
        this.logInDT = logInDT;
    }

    public int getLoginId() {
        return loginId;
    }

    public void setLoginId(int loginId) {
        this.loginId = loginId;
    }

    public Long getLogoutDT() {
        return logoutDT;
    }

    public void setLogoutDT(Long logoutDT) {
        this.logoutDT = logoutDT;
    }

    public int getRegId() {
        return regId;
    }

    public void setRegId(int regId) {
        this.regId = regId;
    }
}
