package com.ptit.exercise_05.dto;

public class JobWishRequest {
    private String wisherName;
    private String desiredJob;

    public JobWishRequest() {}

    public JobWishRequest(String wisherName, String desiredJob) {
        this.wisherName = wisherName;
        this.desiredJob = desiredJob;
    }

    public String getWisherName() {
        return wisherName;
    }

    public void setWisherName(String wisherName) {
        this.wisherName = wisherName;
    }

    public String getDesiredJob() {
        return desiredJob;
    }

    public void setDesiredJob(String desiredJob) {
        this.desiredJob = desiredJob;
    }
}
