package com.ptit.exercise_05.dto;

public class ItemWishRequest {
    private String wisherName;
    private String itemName;

    public ItemWishRequest() {}

    public ItemWishRequest(String wisherName, String itemName) {
        this.wisherName = wisherName;
        this.itemName = itemName;
    }

    public String getWisherName() {
        return wisherName;
    }

    public void setWisherName(String wisherName) {
        this.wisherName = wisherName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
