package com.ptit.exercise_05.dto;

public class WishResponse {
    private String message;

    public WishResponse() {}

    public WishResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
