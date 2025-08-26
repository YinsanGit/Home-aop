package com.example.AOP.auditlogging.controller;

import com.example.AOP.auditlogging.annotation.AuditFilter;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountContoller {


    @AuditFilter
    @GetMapping("/test")
    public String testMethod() throws InterruptedException {
        Thread.sleep(2000);  // Simulating some delay
        return "Request processed";
    }

}
