package com.example.profile_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfileServiceController {
//	@Value("${app.instance}")
//    private String instance;
    @GetMapping("/api/user/{id}")
    public Map<String, Object> getUser(@PathVariable String id) {
        Map<String, Object> user = new HashMap<>();
        user.put("userId", "u123");
        user.put("name", "Amit Sharma");
        user.put("vpa","amit@ybl");
        user.put("bankAccount", "ICICI-XXXX45");
        return user;
    
}

}
