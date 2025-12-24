package com.example.demo.controller;

import java.util.Map;
import java.util.UUID;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/uuid")
    public Map<String, String> getUuid() {
        return Map.of("Answer", UUID.randomUUID().toString());
    }
}
