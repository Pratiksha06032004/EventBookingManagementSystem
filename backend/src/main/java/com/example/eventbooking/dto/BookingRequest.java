package com.example.eventbooking.dto;
import jakarta.validation.constraints.*;
public class BookingRequest { @NotNull public Long eventId; @Min(1) public int quantity; }
