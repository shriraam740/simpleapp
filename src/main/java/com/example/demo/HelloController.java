package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of("message", "Hello from simple-demo-service", "status", "ok");
    }

    @GetMapping("/")
    public String root() {
        return "simple-demo-service is running";
    }
}
