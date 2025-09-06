package com.example.eCommerce.Authintaction;

import java.security.Key;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class AuthintactionJwtUtil {
	private final String SECRET_KEY = "thisIsMySecretKeyThatCanBe32Chareters"; // your secret
	private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes()); // use for signing
	private final long EXPIRATION = 1000 * 60 * 60; // 1 hour

	public String generateToken(String username) {
		return Jwts.builder().setSubject(username).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
				.signWith(key, SignatureAlgorithm.HS256) // <-- use Key here
				.compact();
	}

	public String extractUsername(String token) {
		Claims claims = Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
		return claims.getSubject();
	}

	public boolean validateToken(String token, UserDetails userDetails) {
		String username = extractUsername(token);
		return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
	}

	private boolean isTokenExpired(String token) {
	    try {
	        Claims claims = Jwts.parserBuilder()
	                .setSigningKey(key)
	                .build()
	                .parseClaimsJws(token)
	                .getBody();

	        Date expiration = claims.getExpiration();
	        if (expiration == null) {
	            // Treat tokens without expiration as expired
	            return true;
	        }
	        return expiration.before(new Date());

	    } catch (io.jsonwebtoken.ExpiredJwtException e) {
	        // token already expired
	        return true;
	    } catch (Exception e) {
	        // invalid token
	        return true;
	    }
	}
}
