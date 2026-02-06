package com.example.chatapp;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class User {
    private int userId;
    private String username;
    private String email;
    private String password;
    private String confirmPassword;
    private Long userPhone;
    ExecutorService executorService = Executors.newCachedThreadPool();

    public interface UserCallback{
        void onSuccess();
        void onFailure(String errorMessage);
    }

    interface LoginCallback {
        void onSuccess(int regId);
        void onFailure(String errorMessage);
    }

    public interface GetUserCallback{
        void onSuccess(List<TextMessage> users);
        void onFailure(String errorMessage);
    }


    public User(){
    }

    public User(String username,Long userPhone, String password, String confirmPassword){
        this.username = username;
        this.email = email;
        this.userPhone = userPhone;
        this.password = password;
        this.confirmPassword = confirmPassword;
    }

    public User(String email, String password, Long userPhone){
        this.email = email;
        this.password = password;
        this.userPhone = userPhone;
    }

    public User(Long userPhone, String email){
        this.userPhone = userPhone;
        this.email = email;
    }

    public User(String username, String password){
        this.username = username;
        this.password = password;
    }

    public ExecutorService getExecutorService() {
        return executorService;
    }

    public void setExecutorService(ExecutorService executorService) {
        this.executorService = executorService;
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

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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
