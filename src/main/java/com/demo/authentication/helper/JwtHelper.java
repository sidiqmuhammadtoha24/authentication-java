package com.demo.authentication.helper;

import com.demo.authentication.exception.AccessDeniedException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.security.core.userdetails.UserDetails;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Objects;

public class JwtHelper {
    private static final SecretKey SECRET_KEY = Jwts.SIG.HS256.key().build();
    private static final int EXPIRATION_MINUTES = 60;

    public static String generateToken(String email){
        Instant now = Instant.now();

        return Jwts.builder()
                .subject(email)
                .issuedAt(Date.from(now))
                .expiration(Date.from(now.plus(EXPIRATION_MINUTES, ChronoUnit.MINUTES)))
                .signWith(SECRET_KEY)
                .compact();
    }

    public static Claims getTokenBody(String token){
        try {
            return Jwts.parser()
                    .verifyWith(SECRET_KEY)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        }catch (SignatureException | ExpiredJwtException e){
            throw new AccessDeniedException("Access denied " + e.getMessage());
        }
    }

    public static String extractEmail(String token){
        return getTokenBody(token).getSubject();
    }

    public static boolean isExperiedToken(String token){
        Claims claims = getTokenBody(token);
        return claims.getExpiration().before(new Date());
    }


    public static Boolean validateToken(String token, UserDetails userDetails){
        final String email = extractEmail(token);
        return (email.equals(userDetails.getUsername())) && !isExperiedToken(token);
    }
}
