package com.example.eventbooking.dto;
import jakarta.validation.constraints.*;
public class RegisterRequest { @NotBlank public String name; @Email @NotBlank public String email; @Size(min=6) public String password; }
