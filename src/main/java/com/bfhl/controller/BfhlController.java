package com.bfhl.controller;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import com.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class BfhlController {
    
    @Autowired
    private BfhlService bfhlService;
    
    @PostMapping("/bfhl")
    public ResponseEntity<BfhlResponse> processBfhl(@Valid @RequestBody BfhlRequest request) {
        try {
            BfhlResponse response = bfhlService.processData(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Return error response with 200 status as per requirement
            BfhlResponse errorResponse = new BfhlResponse(
                false,
                "sanjana_r_29072004",
                "sanjana.r2022@vitstudent.ac.in",
                "22BCE2766",
                null,
                null,
                null,
                null,
                "0",
                ""
            );
            return ResponseEntity.ok(errorResponse);
        }
    }
    
    // Optional GET endpoint for health check
    @GetMapping("/bfhl")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("API is running");
    }
    
    // Root endpoint
    @GetMapping("/")
    public ResponseEntity<String> root() {
        return ResponseEntity.ok("BFHL API is running. Use POST /bfhl to process data.");
    }
}
