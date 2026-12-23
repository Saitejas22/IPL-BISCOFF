package com.edutech.progressive.jwt;

import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.edutech.progressive.entity.User;
import com.edutech.progressive.repository.UserRepository;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private static final long EXPIRATION_TIME = 36000000L;

    private static final SecretKey SECRET_KEY = initializeKey();

    @Autowired(required = false)
    private UserRepository userRepository;

    public JwtUtil() {
    }

    private static SecretKey initializeKey() {

        String encodedSecret = System.getenv("JWT_SECRET");

        if (encodedSecret == null ||
                encodedSecret.trim().isEmpty()) {

            encodedSecret = System.getProperty("jwt.secret");
        }

        if (encodedSecret != null &&
                !encodedSecret.trim().isEmpty()) {

            byte[] keyBytes = Base64.getDecoder()
                    .decode(encodedSecret.trim());

            return Keys.hmacShaKeyFor(keyBytes);
        }

        return Keys.secretKeyFor(SignatureAlgorithm.HS256);
    }

    public String generateToken(String username) {

        Map<String, Object> claims = new HashMap<>();

        if (userRepository != null) {

            User user = userRepository.findByUsername(username);

            if (user != null) {

                claims.put("role", user.getRole());
            }
        }

        long currentTime = System.currentTimeMillis();

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(currentTime))
                .setExpiration(
                        new Date(currentTime + EXPIRATION_TIME))
                .signWith(
                        SECRET_KEY,
                        SignatureAlgorithm.HS256)
                .compact();
    }

    public Claims extractAllClaims(String token) {

        if (token == null || token.trim().isEmpty()) {
            return null;
        }

        try {

            return Jwts.parserBuilder()
                    .setSigningKey(SECRET_KEY)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

        } catch (Exception e) {

            return null;
        }
    }

    public String extractUsername(String token) {

        Claims claims = extractAllClaims(token);

        if (claims == null) {
            return null;
        }

        return claims.getSubject();
    }

    public boolean isTokenExpired(String token) {

        Claims claims = extractAllClaims(token);

        if (claims == null) {
            return true;
        }

        Date expiration = claims.getExpiration();

        if (expiration == null) {
            return true;
        }

        return !expiration.after(new Date());
    }

    public boolean validateToken(
            String token,
            UserDetails userDetails) {

        if (token == null || userDetails == null) {
            return false;
        }

        Claims claims = extractAllClaims(token);

        if (claims == null) {
            return false;
        }

        String username = claims.getSubject();

        Date expiration = claims.getExpiration();

        if (username == null || expiration == null) {
            return false;
        }

        return username.equals(userDetails.getUsername())
                && expiration.after(new Date());
    }
}
