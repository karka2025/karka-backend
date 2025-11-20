package com.example.karka.Config;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date; 
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
    // ✅ Strong 256-bit key (at least 32 bytes)
    private static final String SECRET_KEY = "d4c3b2aef7845f8a9a3f6b248d296e4a9fb7c133ac9cc9f987a556bb4f998b73";
    
    // ✅ Reusable signing key method
    private Key getSigningKey() {
    	return Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
    }
	
    // ✅ Generate JWT token
	public String generateToken(String username) {
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*60*24))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256)
				.compact();
	}
	
	// ✅ Extract username from token
	public String extractUsername(String token) {
		return extractAllClaims(token).getSubject();
		
	}
	
	 // ✅ Extract all claims	
	public Claims extractAllClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSigningKey())
				.build()
				.parseClaimsJws(token)
				.getBody();	
	}
	
	public boolean validateToken(String token,UserDetails userdetails) {
		final String username = extractUsername(token);
		return (username.equals(userdetails.getUsername())  && !isTokenExpired(token));
		
	}

	private boolean isTokenExpired(String token) {
		Date exiting = Jwts.parserBuilder()
				.setSigningKey(getSigningKey())
				.build()
				.parseClaimsJws(token)
				.getBody()
				.getExpiration();
		 return exiting.before(new Date());
	}
}
