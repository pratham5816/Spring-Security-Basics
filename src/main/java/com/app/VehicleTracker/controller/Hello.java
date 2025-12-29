package com.app.VehicleTracker.controller;

import jakarta.servlet.http.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    @GetMapping("/api")
    public String myHello(HttpServletRequest request)
    {
        return "hello World " + request.getSession().getId();
    }
}
