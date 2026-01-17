package com.springsecurity.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/normal")
public class NormalController {

    @RequestMapping("/welcome")
    public String normalUrl() {
        return "Welcome to NORMAL page";
    }
}
