package com.java.microservice.user_service.exception;


import com.fasterxml.jackson.databind.exc.InvalidFormatException;

import com.java.microservice.user_service.payloads.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /* ---------------- Resource Not Found ---------------- */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage(), false, HttpStatus.NOT_FOUND.value()),
                HttpStatus.NOT_FOUND
        );
    }

    /* ---------------- Validation Errors ---------------- */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationErrors(MethodArgumentNotValidException ex) {

        Map<String, String> fieldErrors = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            fieldErrors.put(fieldName, error.getDefaultMessage());
        });

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("errors", fieldErrors);
        response.put("timestamp", System.currentTimeMillis());

        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    /* ---------------- Enum / Invalid JSON Errors ---------------- */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse> handleEnumErrors(HttpMessageNotReadableException ex) {

        String message = "Invalid request payload";

        if (ex.getCause() instanceof InvalidFormatException invalidEx
                && invalidEx.getTargetType().isEnum()) {

            String fieldName = String.valueOf(invalidEx.getPath().get(0).getIndex());
            String invalidValue = invalidEx.getValue().toString();

            message = "Invalid value '" + invalidValue + "' for field '" + fieldName +
                    "'. Allowed values are: " +
                    Arrays.toString(invalidEx.getTargetType().getEnumConstants());
        }

        return new ResponseEntity<>(
                new ApiResponse(message, false, HttpStatus.BAD_REQUEST.value()),
                HttpStatus.BAD_REQUEST
        );
    }

    /* ---------------- Custom API Exception ---------------- */
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiResponse> handleApiException(ApiException ex) {
        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage(), false, HttpStatus.BAD_REQUEST.value()),
                HttpStatus.BAD_REQUEST
        );
    }

    /* ---------------- Conflict (Duplicate Email/Mobile) ---------------- */
    @ExceptionHandler(ResourceConflictException.class)
    public ResponseEntity<ApiResponse> handleConflict(ResourceConflictException ex) {
        return new ResponseEntity<>(
                new ApiResponse(ex.getMessage(), false, HttpStatus.CONFLICT.value()),
                HttpStatus.CONFLICT
        );
    }

    /* ---------------- Fallback (LAST) ---------------- */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleAll(Exception ex) {
        return new ResponseEntity<>(
                new ApiResponse("Internal server error", false,
                        HttpStatus.INTERNAL_SERVER_ERROR.value()),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
