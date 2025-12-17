package com.example.healthcareclaimportal.exception;

import com.example.healthcareclaimportal.constant.ExceptionConstant;
import com.example.healthcareclaimportal.constant.LogConstant;
import com.example.healthcareclaimportal.response.ApiResponse;
import com.example.healthcareclaimportal.util.ResponseBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;


@ControllerAdvice
@RestController
@Slf4j
public class GlobalExceptionHandler {

    // 🔹 Handle Bad Request
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<?>> handleBadRequest(IllegalArgumentException ex) {
        log.error(LogConstant.BAD_REQUEST, ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ResponseBuilder.failure(ex.getMessage()));
    }

    // 🔹 Handle Conflict
    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiResponse<?>> handleConflict(IllegalStateException ex) {
        log.error(LogConstant.CONFLICT, ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ResponseBuilder.failure(ex.getMessage()));
    }

    // 🔹 Handle All Other Exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleAll(Exception ex) {
        log.error(LogConstant.INTERNAL_SERVER, ex);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ResponseBuilder.failure(ExceptionConstant.INTERNAL_SERVER_ERROR));
    }
}
