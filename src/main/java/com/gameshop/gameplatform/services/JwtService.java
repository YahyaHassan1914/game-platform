package com.gameshop.gameplatform.services;

import com.gameshop.gameplatform.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JwtService {

    @Autowired
    private JwtUtils jwtUtils;

    public String generateToken(String username, String role) {
        return jwtUtils.generateToken(username, role);
    }

    public boolean validateToken(String token) {
        return jwtUtils.validateToken(token);
    }

    public String getUsername(String token) {
        return jwtUtils.getUsername(token);
    }

    public String getRole(String token) {
        return jwtUtils.getRole(token);
    }
}
