package com.ptc.cbops.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Maps to http://localhost:8080/
    @GetMapping("/")
    public String index() {
        return "Cbops application is up and running!";
    }

    // Maps to http://localhost:8080/hello or http://localhost:8080/hello?name=YourName
    @GetMapping("/hello")
    public String sayHello(@RequestParam(defaultValue = "User") String name) {
        return "Hello, " + name + "! Welcome to Spring Boot.";
    }
}