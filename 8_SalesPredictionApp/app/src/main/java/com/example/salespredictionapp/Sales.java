package com.example.salespredictionapp;

public class Sales {
    private String occasion;
    private int customerCount;
    String workingStatus;
    String discountStatus;
    String calendarDay;
    String storeType;
    String amount;

    public Sales(){

    }

    public Sales(String occasion, int customerCount, String workingStatus, String discountStatus, String calendarDay, String storeType){
        this.occasion = occasion;
        this.customerCount = customerCount;
        this.workingStatus = workingStatus;
        this.discountStatus = discountStatus;
        this.calendarDay = calendarDay;
        this.storeType = storeType;
    }

    public Sales(String occasion, int customerCount, String workingStatus, String discountStatus, String calendarDay, String storeType, String amount) {
        this.occasion = occasion;
        this.customerCount = customerCount;
        this.workingStatus = workingStatus;
        this.discountStatus = discountStatus;
        this.calendarDay = calendarDay;
        this.storeType = storeType;
        this.amount = amount;
    }

    public String getOccasion() {
        return occasion;
    }

    public int getCustomerCount() {
        return customerCount;
    }

    public String getWorkingStatus() {
        return workingStatus;
    }

    public String getDiscountStatus() {
        return discountStatus;
    }

    public String getCalendarDay() {
        return calendarDay;
    }

    public String getStoreType() {
        return storeType;
    }

    public String getAmount() {
        return amount;
    }
}
