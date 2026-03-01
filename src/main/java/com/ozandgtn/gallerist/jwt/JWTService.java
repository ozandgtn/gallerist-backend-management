package com.ozandgtn.gallerist.jwt;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
	
	public static final String SECRET_KEY = "your_secret_key" ;

	public String generateToken(UserDetails userDetails) {
		return Jwts.builder()
		 .setSubject(userDetails.getUsername())
		 .setIssuedAt(new Date(System.currentTimeMillis()))
		 .setExpiration(new Date(System.currentTimeMillis() +  1000 * 60 * 60 * 2 ))
		 .signWith(getKey() , SignatureAlgorithm.HS256)
		 .compact();
	}
	
	public Object getClaimsByKey(String token , String key) {
		Claims claims = getClaims(token);
		return claims.get(key);
		
	}
	
	public Claims getClaims(String token) {
		Claims claims =  Jwts
				.parserBuilder()
				.setSigningKey(getKey())
				.build()
				.parseClaimsJws(token).getBody();
	return claims;
	}
	
	public <T> T exportToken(String token , Function<Claims, T> claimsFunction) {
		Claims claims = getClaims(token);
		return claimsFunction.apply(claims);
	}
	
	
	public String getUsernameByTokenString(String token) {
		return exportToken(token, Claims::getSubject);
	}
	
	public boolean isTokenExpire(String token) {
		Date expireDate = exportToken(token, Claims::getExpiration);
		return new Date().before(expireDate);
	}
	
	
	
	public Key getKey() {
		byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
		return Keys.hmacShaKeyFor(keyBytes);
	}

	
	
}
