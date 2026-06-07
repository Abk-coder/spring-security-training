package com.akd.springsecurity.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicAuthController {

    @GetMapping("/ping")
    public String helloWorld() {
        return "Hello World";
    }
}
