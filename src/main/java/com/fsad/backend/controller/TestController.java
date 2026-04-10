package com.fsad.backend.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    // ✅ ADMIN APIs
    @PostMapping("/admin/add")
    public String addEmployee() {
        return "Admin added employee";
    }

    @DeleteMapping("/admin/delete")
    public String deleteEmployee() {
        return "Admin deleted employee";
    }

    // ✅ EMPLOYEE API
    @GetMapping("/employee/profile")
    public String profile() {
        return "Employee profile";
    }

    // ✅ PUBLIC API
    @GetMapping("/test/public")
    public String publicApi() {
        return "Public API - No Token Needed";
    }

    // ✅ ADMIN TEST API
    @GetMapping("/test/admin")
    public String adminApi() {
        return "Admin Access Success";
    }

    // ✅ EMPLOYEE TEST API
    @GetMapping("/test/employee")
    public String employeeApi() {
        return "Employee Access Success";
    }
}