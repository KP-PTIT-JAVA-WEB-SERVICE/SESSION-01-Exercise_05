package com.ptit.exercise_05.entity;

import java.time.LocalDateTime;

public class WishLog {
    private int id;
    private String wishType;
    private String wisherName;
    private String details;
    private String status;
    private String message;
    private LocalDateTime timestamp;

    public WishLog() {}

    public WishLog(int id, String wishType, String wisherName, String details, String status, String message, LocalDateTime timestamp) {
        this.id = id;
        this.wishType = wishType;
        this.wisherName = wisherName;
        this.details = details;
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getWishType() {
        return wishType;
    }

    public void setWishType(String wishType) {
        this.wishType = wishType;
    }

    public String getWisherName() {
        return wisherName;
    }

    public void setWisherName(String wisherName) {
        this.wisherName = wisherName;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
