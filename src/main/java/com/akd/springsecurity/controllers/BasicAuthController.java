package com.akd.springsecurity.controllers;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BasicAuthController {

    @GetMapping("/ping")
    public String helloWorld() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        return "Hello World";
    }
}
