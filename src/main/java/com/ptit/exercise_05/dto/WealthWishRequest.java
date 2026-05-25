package com.ptit.exercise_05.dto;

public class WealthWishRequest {
    private String wisherName;
    private Long amount;

    public WealthWishRequest() {}

    public WealthWishRequest(String wisherName, Long amount) {
        this.wisherName = wisherName;
        this.amount = amount;
    }

    public String getWisherName() {
        return wisherName;
    }

    public void setWisherName(String wisherName) {
        this.wisherName = wisherName;
    }

    public Long getAmount() {
        return amount;
    }

    public void setAmount(Long amount) {
        this.amount = amount;
    }
}
