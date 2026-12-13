package com.example.first_rest_controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/items")
public class ApiController {

    @GetMapping
    public List<ItemResponse> getAllItems() {
        return List.of(
                new ItemResponse(1L, "Laptop", "Available"),
                new ItemResponse(2L, "Keyboard", "In Use")
        );
    }

    @GetMapping("/{id}")
    public ItemResponse getItemById(@PathVariable Long id) {
        return new ItemResponse(id, "Sample Item " + id, "Available");
    }

    @PostMapping
    public ItemResponse createItem(@RequestBody ItemResponse request) {
        return new ItemResponse(99L, request.name(), "Created");
    }
}