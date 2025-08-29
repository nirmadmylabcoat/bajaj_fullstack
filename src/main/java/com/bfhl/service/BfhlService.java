package com.bfhl.service;

import com.bfhl.dto.BfhlRequest;
import com.bfhl.dto.BfhlResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlService {
    
    // User details - Replace with your actual details
    private static final String USER_ID = "sanjana_r_29072004";
    private static final String EMAIL = "sanjana.r2022@vitstudent.ac.in";
    private static final String ROLL_NUMBER = "22BCE2766";
    
    public BfhlResponse processData(BfhlRequest request) {
        try {
            List<String> data = request.getData();
            
            List<String> oddNumbers = new ArrayList<>();
            List<String> evenNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialCharacters = new ArrayList<>();
            List<Character> allAlphabets = new ArrayList<>();
            
            long sum = 0;
            
            for (String item : data) {
                if (item == null || item.isEmpty()) {
                    continue;
                }
                
                // Check if it's a number
                if (isNumeric(item)) {
                    long number = Long.parseLong(item);
                    sum += number;
                    
                    if (number % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                }
                // Check if it's alphabetic (single character or string)
                else if (isAlphabetic(item)) {
                    alphabets.add(item.toUpperCase());
                    
                    // Collect all individual alphabetic characters for concatenation
                    for (char c : item.toCharArray()) {
                        if (Character.isLetter(c)) {
                            allAlphabets.add(c);
                        }
                    }
                }
                // Everything else is special character
                else {
                    specialCharacters.add(item);
                }
            }
            
            // Create concatenated string in reverse order with alternating caps
            String concatString = createConcatenatedString(allAlphabets);
            
            return new BfhlResponse(
                true,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                String.valueOf(sum),
                concatString
            );
            
        } catch (Exception e) {
            // Return error response
            return new BfhlResponse(
                false,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>(),
                "0",
                ""
            );
        }
    }
    
    private boolean isNumeric(String str) {
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    private boolean isAlphabetic(String str) {
        return str.chars().allMatch(Character::isLetter);
    }
    
    private String createConcatenatedString(List<Character> alphabets) {
        if (alphabets.isEmpty()) {
            return "";
        }
        
        // Reverse the order
        Collections.reverse(alphabets);
        
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < alphabets.size(); i++) {
            char c = alphabets.get(i);
            
            // Alternating caps: even index = uppercase, odd index = lowercase
            // This matches the expected output pattern
            if (i % 2 == 0) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(Character.toLowerCase(c));
            }
        }
        
        return result.toString();
    }
}
