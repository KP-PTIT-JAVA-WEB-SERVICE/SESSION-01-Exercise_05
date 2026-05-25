package com.ptit.exercise_05.exception;

public class InvalidWishException extends RuntimeException {
    public InvalidWishException(String message) {
        super(message);
    }
}
