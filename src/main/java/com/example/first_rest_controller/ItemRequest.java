package com.example.first_rest_controller;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ItemRequest(
        @NotBlank(message = "Item name is required")
        @Size(min = 2, max = 50, message = "Item name must be between 2 and 50 characters")
        String name,

        @NotBlank(message = "Status is required")
        String status
) {}