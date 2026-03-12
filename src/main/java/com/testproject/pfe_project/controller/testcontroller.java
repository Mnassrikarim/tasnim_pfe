package com.testproject.pfe_project.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class testcontroller {

    @RequestMapping("")
    public String hello() {
        return "Hello, World! Spring Boot is working!";
    }
    
}
