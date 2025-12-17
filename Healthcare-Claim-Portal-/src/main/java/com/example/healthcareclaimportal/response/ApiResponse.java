package com.example.healthcareclaimportal.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private boolean success;     // true if operation successful
    private boolean list;        // true if response is a list
    private T data;              // actual data payload
    private boolean displayForm; // for UI control (optional)
    private String message;      // success or error message
}

