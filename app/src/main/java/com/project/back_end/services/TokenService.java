package com.project.back_end.services;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class TokenService {

    private Map<String, String> tokenStore = new HashMap<>();

    public String generateToken(String email) {
        String token = UUID.randomUUID().toString();
        tokenStore.put(token, email);
        return token;
    }

    public String validateToken(String token) {
        return tokenStore.get(token);
    }

    public boolean isValidToken(String token) {
        return tokenStore.containsKey(token);
    }

    public void removeToken(String token) {
        tokenStore.remove(token);
    }
}
