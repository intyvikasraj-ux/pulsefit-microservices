package com.klu.springmvc.service;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {

    private final String key =
            "mySuperSecretKeyForJWTAuthentication123456789";

    private final SecretKey skey =
            Keys.hmacShaKeyFor(key.getBytes());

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