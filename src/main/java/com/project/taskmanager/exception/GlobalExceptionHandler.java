package com.project.taskmanager.exception;

import com.project.taskmanager.payload.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 1. Handle Resource Not Found (e.g., Task not found)
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        log.error("Resource Not Found: {}", ex.getMessage());
        return new ResponseEntity<>(new ApiResponse(false, ex.getMessage(), null), HttpStatus.NOT_FOUND);
    }

    // 2. Handle Validation Errors (e.g., Blank Name, Bad Email)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        // Extract the specific error message (e.g., "Email is required")
        String errorMessage = ex.getBindingResult().getFieldError().getDefaultMessage();

        log.error("Validation Error: {}", errorMessage);
        return new ResponseEntity<>(new ApiResponse(false, errorMessage, null), HttpStatus.BAD_REQUEST);
    }

    // 3. Handle Database Duplicates (Safety Net)
    // Even though we check in Service, if a race condition happens, this catches it.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse> handleDuplicateEntry(DataIntegrityViolationException ex) {
        log.error("Database Error: {}", ex.getMessage());
        return new ResponseEntity<>(new ApiResponse(false, "This entry already exists (Duplicate)", null), HttpStatus.CONFLICT);
    }

    // 4. Handle "Everything Else" (Generic Crash)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGlobalException(Exception ex) {
        log.error("Unexpected Error: {}", ex.getMessage());
        return new ResponseEntity<>(new ApiResponse(false, "An internal error occurred: " + ex.getMessage(), null), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}