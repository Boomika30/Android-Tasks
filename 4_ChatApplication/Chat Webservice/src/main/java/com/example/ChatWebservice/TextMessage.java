package com.example.ChatWebservice;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Chat")
public class TextMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ChatID")
    private int chatId;

    @JsonProperty("message")
    @Column(name = "ChatMessages")
    private String message;

    @Column(name = "ReceiverName")
    private String receiverName;

    @JsonProperty("userId")
    @Column(name = "UserID")
    private int userId;

    @Column(name = "chat_dt")
    private String chatted_dt;

    private Long number;
    private boolean currentUser;

    public TextMessage(){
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

    public TextMessage(int chatId, String message, String receiverName, int userId, String chatted_dt){
        this.chatId = chatId;
        this.message = message;
        this.receiverName = receiverName;
        this.userId = userId;
        this.chatted_dt = chatted_dt;
    }

    public TextMessage(String receiverName, int userId){
        this.receiverName = receiverName;
        this.userId = userId;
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
