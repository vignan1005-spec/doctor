package com.example.doctor.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000" , methods = {RequestMethod.GET, RequestMethod.POST , RequestMethod.PUT})
public class ApiController {

    @GetMapping("/ping")
    public ResponseEntity<String> ping() {
        return ResponseEntity.ok("pong");
    }

    @GetMapping("/doctors")
    public List<Map<String, Object>> listDoctors() {
        List<Map<String, Object>> docs = new ArrayList<>();
        Map<String, Object> d1 = new HashMap<>();
        d1.put("id", "1");
        d1.put("name", "Dr. Alice");
        d1.put("specialization", "Cardiology");
        d1.put("fee", 50);
        docs.add(d1);

        Map<String, Object> d2 = new HashMap<>();
        d2.put("id", "2");
        d2.put("name", "Dr. Bob");
        d2.put("specialization", "Dermatology");
        d2.put("fee", 40);
        docs.add(d2);

        return docs;
    }

    @PostMapping("/book")
    public ResponseEntity<Map<String, Object>> bookAppointment(@RequestBody Map<String, Object> payload) {
        // very basic fake booking response
        Map<String, Object> resp = new HashMap<>();
        resp.put("status", "ok");
        resp.put("appointmentId", UUID.randomUUID().toString());
        resp.put("details", payload);
        return ResponseEntity.ok(resp);
    }
}

