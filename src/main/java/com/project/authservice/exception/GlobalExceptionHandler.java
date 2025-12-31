package com.project.authservice.exception;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiError> handle(RuntimeException ex) {
        return ResponseEntity
                .badRequest()
                .body(new ApiError(ex.getMessage()));
    }
}
