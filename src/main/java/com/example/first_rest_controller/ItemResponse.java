package com.example.first_rest_controller;

public record ItemResponse(
        Long id,
        String name,
        String status
) {}