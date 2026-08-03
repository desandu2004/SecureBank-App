package com.securebank.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Map;

@Controller
public class BankController {

    @GetMapping("/")
    public String home() {
        return "redirect:/login.html";
    }

    @GetMapping("/api/health")
    @ResponseBody
    public Map<String, String> health() {
        return Map.of("status", "UP", "time", Instant.now().toString());
    }

    @PostMapping("/api/login")
    @ResponseBody
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginRequest request) {
        // Demonstration only: no real credentials are stored or authenticated.
        return ResponseEntity.ok(Map.of(
                "message", "Login request validated",
                "user", request.username()
        ));
    }

    @PostMapping("/api/transfer")
    @ResponseBody
    public ResponseEntity<Map<String, String>> transfer(@Valid @RequestBody TransferRequest request) {
        return ResponseEntity.ok(Map.of(
                "message", "Transfer request accepted for demonstration",
                "recipient", request.recipient(),
                "amount", request.amount().toPlainString()
        ));
    }

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record TransferRequest(
            @NotBlank String recipient,
            @DecimalMin(value = "0.01") BigDecimal amount
    ) {}
}
