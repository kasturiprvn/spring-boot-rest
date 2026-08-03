package com.javageek2026.rest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HellController {

    @GetMapping(value = "hello")
    public String sayHello(@RequestParam String param) {
        return "Hello "+param;
    }
}
