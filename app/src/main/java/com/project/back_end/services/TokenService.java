package com.project.back_end.services;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
@Service
public class TokenService {
    private String secret = "mySuperSecretKeyForHospitalManagementSystem1234567890";
    private long expirationTime = 86400000;
    private SecretKey getSigningKey() { return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); }
    public String generateToken(String email) {
        Date now = new Date();
        return Jwts.builder().subject(email).issuedAt(now).expiration(new Date(now.getTime() + expirationTime)).signWith(getSigningKey()).compact();
    }
    public String validateToken(String token) {
        try { return Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload().getSubject(); } catch (Exception e) { return null; }
    }
    public boolean isValidToken(String token) { return validateToken(token) != null; }
    public void removeToken(String token) {}
}
