package com.hamza.transaction.backend.user.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Date;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class JwtUtil {

    private final SecretKey key;
    private final long expMs;

    // Pull from properties or env; provide a dev default
    public JwtUtil(
            @Value("${app.jwt.secret:change-this-dev-secret-change-this-dev-secret-1234567890}") String secret,
            @Value("${app.jwt.expiration-ms:3600000}") long expMs
    ) {
        // Must be long enough for HS256 (>= 256 bits i.e. >= 32 bytes)
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expMs = expMs;
    }

    public String generateToken(String username, Set<String> roles){
        Date now = new Date();
        Date exp = new Date(now.getTime() + expMs);
        return Jwts.builder()
                .subject(username)
                .claim("roles", roles)
                .issuedAt(now)
                .expiration(exp)

                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    public Jws<Claims> parse(String token){
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token);
    }

    public String getUsername(String token){
        return parse(token).getPayload().getSubject();
    }

    @SuppressWarnings("unchecked")
    public Set<String> getRoles(String token){
        Object r = parse(token).getPayload().get("roles");
        if (r instanceof Collection<?> c) {
            return c.stream().map(Object::toString).collect(Collectors.toSet());
        }
        return Set.of();
    }
}
