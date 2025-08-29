package com.bfhl.exception;

import com.bfhl.dto.BfhlResponse;
// import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;

@RestControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BfhlResponse> handleValidationException(MethodArgumentNotValidException ex) {
        BfhlResponse errorResponse = new BfhlResponse(
            false,
            "sanjana_r_29072004",
            "sanjana.r2022@vitstudent.ac.in",
            "22BCE2766",
            new ArrayList<>(),
            new ArrayList<>(),
            new ArrayList<>(),
            new ArrayList<>(),
            "0",
            ""
        );
        return ResponseEntity.ok(errorResponse);
    }
    
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleGenericException(Exception ex) {
        BfhlResponse errorResponse = new BfhlResponse(
            false,
            "sanjana_r_29072004",
            "sanjana.r2022@vitstudent.ac.in",
            "22BCE2766",
            new ArrayList<>(),
            new ArrayList<>(),
            new ArrayList<>(),
            new ArrayList<>(),
            "0",
            ""
        );
        return ResponseEntity.ok(errorResponse);
    }
}
