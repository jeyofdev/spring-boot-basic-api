package com.tp_bank_ynpv.demo.infrastructure.driven.security;

import com.tp_bank_ynpv.demo.domain.port.TokenVerifier;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;

import javax.crypto.SecretKey;

public class JwtTokenVerifier implements TokenVerifier {

    private final SecretKey secretKey;

    public JwtTokenVerifier(@Value("${jwt.secret}") String secret) {
        this.secretKey = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(secret)
        );
    }

    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    @Override
    public boolean isValid(String token) {
        try {
            extractClaims(token);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    @Override
    public String getUserId(String token) {
        return extractClaims(token).getSubject();
    }

    @Override
    public String getEmail(String token) {
        return extractClaims(token).get("email", String.class);
    }

    @Override
    public String getClientId(String token) {
        return extractClaims(token).get("clientId", String.class);
    }
}