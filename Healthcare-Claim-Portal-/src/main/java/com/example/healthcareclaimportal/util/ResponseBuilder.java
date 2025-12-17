package com.example.healthcareclaimportal.util;

import com.example.healthcareclaimportal.response.ApiResponse;

import java.util.List;

public class ResponseBuilder {

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .success(true)
                .list(data instanceof List)
                .data(data)
                .displayForm(true)
                .message("Operation successful")
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .success(true)
                .list(data instanceof List)
                .data(data)
                .displayForm(true)
                .message(message)
                .build();
    }

    public static <T> ApiResponse<T> failure(String message) {
        return ApiResponse.<T>builder()
                .success(false)
                .list(false)
                .data(null)
                .displayForm(false)
                .message(message)
                .build();
    }
}
