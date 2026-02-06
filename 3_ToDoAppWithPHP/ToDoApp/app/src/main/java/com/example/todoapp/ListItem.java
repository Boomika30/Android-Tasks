package com.example.todoapp;

import android.widget.CheckBox;

public class ListItem {
    private Long id;
    private String task;
    private String date;
    private String time;
    private CheckBox isChecked;
    private int update;

    public ListItem(String task) {
        this.task = task;
    }

    public ListItem(Long id, String task) {
        this.id = id;
        this.task = task;
    }

    public ListItem(Long id, String task, String date, String time) {
        this.id = id;
        this.task = task;
        this.date = date;
        this.time = time;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public CheckBox getIsChecked() {
        return isChecked;
    }

    public void setIsChecked(CheckBox isChecked) {
        this.isChecked = isChecked;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getUpdate() {
        return update;
    }

    public void setUpdate(int update) {
        this.update = update;
    }
}
