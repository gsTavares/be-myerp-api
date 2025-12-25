package com.myerp.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {
    
    @GetMapping
    public ResponseEntity<Object> hello(@RequestHeader("X-User-Email") String email) {
        System.out.println("Email: " + email);

        return ResponseEntity.ok().body("Hello World!");
    }

}
