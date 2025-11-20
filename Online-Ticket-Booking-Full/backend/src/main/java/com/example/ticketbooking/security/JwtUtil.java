package com.example.ticketbooking.security;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Claims;
import java.util.Date;
public class JwtUtil {
    private static final String KEY = "verysecretkey_for_demo_change_me";
    public static String generateToken(String username){
        return Jwts.builder().setSubject(username).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis()+3600_000*24)).signWith(SignatureAlgorithm.HS256, KEY).compact();
    }
    public static String extractUsername(String token){
        try{ Claims c = Jwts.parser().setSigningKey(KEY).parseClaimsJws(token).getBody(); return c.getSubject(); }catch(Exception e){return null;}
    }
}
