package com.javageek2026.rest.controller;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController(value = "/hello")
public class HellController {

    public String sayHello(@RequestParam String param) {
        return "Hell "+param;
    }
}
