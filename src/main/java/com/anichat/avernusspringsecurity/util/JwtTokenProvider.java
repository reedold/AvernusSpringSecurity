package com.anichat.avernusspringsecurity.util;

import com.anichat.avernusspringsecurity.model.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenProvider {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private int jwtExpiration;

    public String generateToken(String username) {

        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + jwtExpiration);
        Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

        Jwts.builder().setSubject(username).setIssuedAt(now).setExpiration(expirationDate)
                .signWith(key,SignatureAlgorithm.HS256).compact();

    }

    public String getUsernameFromToken(String token) {

        Claims claims = Jwts.parserBuilder()
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.getSubject();

    }

    public boolean validateToken(String token) {

        Jwts.parserBuilder()
                .build()
                .parseClaimsJws(token)
                .getBody();
        return true;
    }

}
