package com.shopme.ecommerce.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {

    // Real world me ye secret key application.properties se aati hai aur bohot secure hoti hai
    private final String JWT_SECRET = "secretKeySecretKeySecretKeySecretKeySecretKeySecretKeySecretKeySecretKey";
    private final int JWT_EXPIRATION_MS = 86400000; // 24 Hours

    private final Key key = Keys.hmacShaKeyFor(JWT_SECRET.getBytes());

    // 1. Token Generate karne ke liye
    public String generateToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date((new Date()).getTime() + JWT_EXPIRATION_MS))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // 2. Token se Email nikaalne ke liye
    public String getEmailFromToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    // 3. Token Validate karne ke liye (Expiry check karne ke liye)
    public boolean validateToken(String authToken) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(authToken);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            System.out.println("Invalid JWT Token: " + e.getMessage());
        }
        return false;
    }
}
