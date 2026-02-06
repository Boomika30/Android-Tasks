package com.example.ChatWebservice;

class LoginResponse {
    private int regId;
    private String message;

    public LoginResponse(int regId) {
        this.regId = regId;
    }

    public int getRegId() { return regId; }
    public void setRegId(int regId) { this.regId = regId; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
