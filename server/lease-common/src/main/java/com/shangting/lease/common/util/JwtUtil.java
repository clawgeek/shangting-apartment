package com.shangting.lease.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${lease.jwt.secret:shangting-lease-platform-jwt-secret-key-2024}")
    private String secret;

    @Value("${lease.jwt.expire-minutes:1440}")
    private long expireMinutes;

    private SecretKey key() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    /**
     * @param subjectId 用户 id
     * @param userType  ADMIN / APP
     * @param username  用户名或手机号
     */
    public String createToken(Long subjectId, String userType, String username) {
        Date now = new Date();
        return Jwts.builder()
                .subject(String.valueOf(subjectId))
                .claim("userType", userType)
                .claim("username", username)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expireMinutes * 60_000))
                .signWith(key())
                .compact();
    }

    public Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(key())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
