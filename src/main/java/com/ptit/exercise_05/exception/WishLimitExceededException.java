package com.ptit.exercise_05.exception;

public class WishLimitExceededException extends RuntimeException {
    public WishLimitExceededException(String message) {
        super(message);
    }
}
