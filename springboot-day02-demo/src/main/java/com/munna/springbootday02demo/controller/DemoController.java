package com.munna.springbootday02demo.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	

    @Value("${app.message}")
    private String message;

    @Value("${app.environment}")
    private String environment;

    @GetMapping("/hello")
    public String hello() {
        return message;
    }

    @GetMapping("/config")
    public String getConfig() {
        return "Environment: " + environment;
    }

}
