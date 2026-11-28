package com.klu.spring.mvc.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import com.klu.springmvc.model.User;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

    // Secret key must be sufficiently long for HS256
    private final String key =
            "mySuperSecretKeyForJWTAuthentication123456789";

    private final SecretKey skey =
            Keys.hmacShaKeyFor(key.getBytes());

    // Generate JWT
    public String generateJWT(User u1) {

        Map<String, Object> claims = new HashMap<>();

        claims.put("id", u1.getId());
        claims.put("username", u1.getUsername());
        claims.put("role", u1.getRole());

        return Jwts.builder()
                .claims(claims)
                .issuedAt(new Date())
                .expiration(
                        new Date(System.currentTimeMillis() + 86400000)
                )
                .signWith(skey)
                .compact();
    }

    // Validate JWT
    public Map<String, Object> validateJWT(String token) throws Exception {

        Claims claims = Jwts.parser()
                .verifyWith(skey)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        if (claims == null ||
                claims.getExpiration().before(new Date())) {

            throw new Exception("Token Failed");
        }

        Map<String, Object> parsedJWT = new HashMap<>();

        parsedJWT.put("id", claims.get("id"));
        parsedJWT.put("username", claims.get("username"));
        parsedJWT.put("role", claims.get("role"));

        return parsedJWT;
    }
}