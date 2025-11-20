package com.example.ticketbooking.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.ticketbooking.service.AuthService;
import com.example.ticketbooking.security.JwtUtil;
import com.example.ticketbooking.model.User;
import java.util.Map;
@RestController @RequestMapping("/api")
public class AuthController {
    @Autowired private AuthService authService;
    @PostMapping("/register") public Map<String,Object> register(@RequestBody Map<String,String> b){
        boolean ok = authService.register(b.get("username"), b.get("password"));
        return Map.of("ok", ok);
    }
    @PostMapping("/login") public Map<String,Object> login(@RequestBody Map<String,String> b){
        User u = authService.authenticate(b.get("username"), b.get("password"));
        if(u==null) return Map.of("ok", false, "error", "invalid");
        String token = JwtUtil.generateToken(u.getUsername());
        return Map.of("ok", true, "token", token, "username", u.getUsername());
    }
}
