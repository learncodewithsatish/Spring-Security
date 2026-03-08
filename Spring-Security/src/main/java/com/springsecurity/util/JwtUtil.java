package com.springsecurity.util;

import com.springsecurity.constants.SecurityConstants;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {

    public String generateToken(String username){
        return Jwts.builder()
                .header().add("typ", "JWT")
                .and()
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 5))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    private Key getKey(){
        byte[] decode = Base64.getDecoder().decode(SecurityConstants.SECRET_KEY);
        return Keys.hmacShaKeyFor(decode);
    }

    private Claims getClaims(String token){
        return Jwts.parser()
                .verifyWith((SecretKey) getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String getUsername(String token){
        Claims claims = getClaims(token);
        return claims.getSubject();
    }

    public boolean isTokenNotExpired(String token){
        Claims claims = getClaims(token);
        Date expiration = claims.getExpiration();
        return expiration.after(new Date());
    }

    public boolean isTokenValid(String token, UserDetails userDetails){
        String username = getUsername(token);
        return username.equals(userDetails.getUsername()) && isTokenNotExpired(token);
    }

}
