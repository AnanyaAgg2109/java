package com.example.demo;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
public class BfhlController {

    // 1. Request DTO defined inline
    public static class BfhlRequest {
        private List<String> data;
        public List<String> getData() { return data; }
        public void setData(List<String> data) { this.data = data; }
    }

    // 2. Response DTO defined inline
    public static class BfhlResponse {
        public boolean is_success;
        public String user_id;
        public String email;
        public String roll_number;
        public List<String> odd_numbers;
        public List<String> even_numbers;
        public List<String> alphabets;
        public List<String> special_characters;
        public String sum;
        public String concat_string;
    }

    @PostMapping
    public ResponseEntity<BfhlResponse> process(@RequestBody BfhlRequest request) {
        BfhlResponse res = new BfhlResponse();
        res.user_id = "john_doe_17091999"; // Change to your details [cite: 25]
        res.email = "john@xyz.com";        // Change to your details [cite: 56]
        res.roll_number = "ABCD123";      // Change to your details [cite: 57]
        
        if (request == null || request.getData() == null) {
            res.is_success = false;
            return ResponseEntity.ok(res);
        }

        List<String> odd = new ArrayList<>();
        List<String> even = new ArrayList<>();
        List<String> alpha = new ArrayList<>();
        List<String> special = new ArrayList<>();
        int totalSum = 0;
        StringBuilder rawAlpha = new StringBuilder();

        for (String item : request.getData()) {
            if (item == null || item.isEmpty()) continue;
            if (item.matches("^-?\\d+$")) {
                int num = Integer.parseInt(item);
                totalSum += num;
                if (num % 2 == 0) even.add(item); else odd.add(item); // Numbers as strings [cite: 43]
            } else if (item.matches("^[a-zA-Z]+$")) {
                alpha.add(item.toUpperCase()); // Convert to uppercase [cite: 11]
                rawAlpha.append(item);
            } else {
                special.add(item);
            }
        }

        // Reverse alpha with alternating caps [cite: 14, 15]
        String reversed = rawAlpha.reverse().toString();
        StringBuilder altCaps = new StringBuilder();
        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            altCaps.append(i % 2 == 0 ? Character.toUpperCase(c) : Character.toLowerCase(c));
        }

        res.is_success = true;
        res.odd_numbers = odd;
        res.even_numbers = even;
        res.alphabets = alpha;
        res.special_characters = special;
        res.sum = String.valueOf(totalSum);
        res.concat_string = altCaps.toString();

        return ResponseEntity.ok(res);
    }
}