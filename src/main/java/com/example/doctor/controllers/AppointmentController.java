package com.example.doctor.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final Map<String, Map<String, Object>> store = new ConcurrentHashMap<>();

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> list() {
        return ResponseEntity.ok(new ArrayList<>(store.values()));
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> create(@RequestBody Map<String, Object> payload) {
        String id = UUID.randomUUID().toString();
        Map<String, Object> entry = new HashMap<>(payload);
        entry.put("id", id);
        entry.put("status", "booked");
        store.put(id, entry);
        return ResponseEntity.ok(entry);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> update(@PathVariable String id, @RequestBody Map<String, Object> payload) {
        Map<String, Object> existing = store.get(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.putAll(payload);
        return ResponseEntity.ok(existing);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable String id) {
        Map<String, Object> existing = store.get(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.put("status", "cancelled");
        return ResponseEntity.noContent().build();
    }
}

