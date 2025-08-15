package com.iptnet.forohub.service.auth;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
  private final Key key;
  private final long expirationMs;

  public JwtService(
      @Value("${app.security.jwt-secret}") String secret,
      @Value("${app.security.jwt-expiration-seconds}") long expSeconds) {
    this.key = Keys.hmacShaKeyFor(secret.getBytes());
    this.expirationMs = expSeconds * 1000;
  }

  public String generateToken(String username) {
    Date now = new Date();
    return Jwts.builder()
        .setSubject(username)
        .setIssuedAt(now)
        .setExpiration(new Date(now.getTime() + expirationMs))
        .signWith(key, SignatureAlgorithm.HS256)
        .compact();
  }

  public String extractUsername(String token) {
    return Jwts.parserBuilder().setSigningKey(key).build()
        .parseClaimsJws(token).getBody().getSubject();
  }
}
