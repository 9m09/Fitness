package com.project.fitness.Security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import com.project.fitness.model.Users;

import jakarta.servlet.http.HttpServletRequest;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {

    private String jwtSecret = "YOUR_BASE64_OR_LONG_SECRET_KEY_HERE";
    private int jwtExpirationMs = 172800000; // 2 Days

    // getting jwt from header
    public String getJwtFromHeader(HttpServletRequest request) {

        String bearerToken = request.getHeader("Authorization");

        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

    // helper method to get secret key
    private SecretKey key() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }


    // generate jwt token
    public String generateToken(Users users) {

        Map<String,Object> claims = new HashMap<>();
        claims.put("role", users.getRole().name());
        claims.put("userName", users.getFirstName()+" "+users.getLastName());
        claims.put("userId", users.getId());

        return Jwts.builder()
                .subject(users.getEmail())
                .claims(claims)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key())
                .compact();
    }

    // public String getUserNameFromJwtToken(String token) {
    //     return Jwts.parser()
    //             .verifyWith(key())
    //             .build()
    //             .parseSignedClaims(token)
    //             .getPayload()
    //             .getSubject();
    // }

    // if this above not here than in filter we can get username and role from claims as we are returning claims in validateJwtToken method

    /**
     * Validate JWT
     */
    public Claims validateJwtToken(String authToken) {

        try {

            return Jwts.parser()
                    .verifyWith(key())
                    .build()
                    .parseSignedClaims(authToken)
                    .getPayload();

        } catch (SecurityException e) {
            System.out.println("Invalid JWT Signature");
        } catch (MalformedJwtException e) {
            System.out.println("Invalid JWT Token");
        } catch (ExpiredJwtException e) {
            System.out.println("JWT Token Expired");
        } catch (UnsupportedJwtException e) {
            System.out.println("JWT Token Unsupported");
        } catch (IllegalArgumentException e) {
            System.out.println("JWT Claims String Empty");
        }
        return null;
    }

}