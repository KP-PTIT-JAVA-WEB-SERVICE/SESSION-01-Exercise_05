package com.ptit.exercise_05.exception;

import com.ptit.exercise_05.dto.WishResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WishLimitExceededException.class)
    public ResponseEntity<WishResponse> handleWishLimitExceeded(WishLimitExceededException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new WishResponse(ex.getMessage()));
    }

    @ExceptionHandler(InvalidWishException.class)
    public ResponseEntity<WishResponse> handleInvalidWish(InvalidWishException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new WishResponse(ex.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<WishResponse> handleGeneralException(Exception ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new WishResponse("Yêu cầu không hợp lệ: " + ex.getMessage()));
    }
}
