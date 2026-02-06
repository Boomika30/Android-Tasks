package com.example.ChatWebservice;

public class Response {
    private String username;
    private Long regId;

    public Response(Long regId, String username) {
        this.regId = regId;
        this.username = username;
    }

    public Long getRegId() {
        return regId;
    }

    public void setRegId(Long regId) {
        this.regId = regId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
