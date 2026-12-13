package com.example.first_rest_controller;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ItemService {

    private final List<ItemResponse> items = new ArrayList<>(List.of(
            new ItemResponse(1L, "Laptop", "Available"),
            new ItemResponse(2L, "Keyboard", "In Use")
    ));
    private final AtomicLong idCounter = new AtomicLong(3);

    public List<ItemResponse> getAllItems() {
        return List.copyOf(items);
    }

    public ItemResponse getItemById(Long id) {
        return items.stream()
                .filter(item -> item.id().equals(id))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item not found with id: " + id));
    }

    public ItemResponse createItem(ItemRequest request) {
        ItemResponse created = new ItemResponse(
                idCounter.getAndIncrement(),
                request.name(),
                request.status()
        );
        items.add(created);
        return created;
    }
}