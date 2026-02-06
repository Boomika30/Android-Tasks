package com.example.chatapp;

public class TextMessage {
    private int chatId;
    private String message;
    private String receiverName;
    private int userId;
    private String chatted_dt;
    private Long number;
    private boolean currentUser;

    public TextMessage(String text_message, String string, Long regId){
    }

    public TextMessage(String chatted_dt, boolean currentUser, String message, int chatId, Long number, String receiverName, int userId) {
        this.chatted_dt = chatted_dt;
        this.currentUser = currentUser;
        this.message = message;
        this.chatId = chatId;
        this.number = number;
        this.receiverName = receiverName;
        this.userId = userId;
    }

    public TextMessage(int chatId, String message,String receiverName, int userId, String chatted_dt){
        this.chatId = chatId;
        this.message = message;
        this.receiverName = receiverName;
        this.userId = userId;
        this.chatted_dt = chatted_dt;
    }

    public TextMessage(String message, String receiverName, int userId){
        this.message = message;
        this.receiverName = receiverName;
        this.userId = userId;
    }

    public TextMessage(String message, int chatId){
        this.message = message;
        this.chatId = chatId;
    }

    public TextMessage(String message){
        this.message = message;
    }

    public String getChattedDT() {
        return chatted_dt;
    }

    public void setChattedDT(String chatted_dt) {
        this.chatted_dt = chatted_dt;
    }

    public boolean isCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(boolean currentUser) {
        this.currentUser = currentUser;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getChatId() {
        return chatId;
    }

    public void setChatId(int chatId) {
        this.chatId = chatId;
    }

    public Long getNumber() {
        return number;
    }

    public void setNumber(Long number) {
        this.number = number;
    }

    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
