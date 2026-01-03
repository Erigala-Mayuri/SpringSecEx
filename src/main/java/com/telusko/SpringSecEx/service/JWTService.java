package com.telusko.SpringSecEx.service;

import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import java.util.function.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTService {
	private String secretKey="";
	
	public JWTService() {
		try {
			KeyGenerator keyGen=KeyGenerator.getInstance("HmacSHA256");
			SecretKey sk= keyGen.generateKey();
			secretKey=Base64.getEncoder().encodeToString(sk.getEncoded());
		} catch (NoSuchAlgorithmException e) {
			
			throw new RuntimeException("Error generating JWT secret key", e);
		}
		
		
	} 
	public String generateToken(String userName)
	{
		Map<String, Object> claims=new HashMap<>();
		return Jwts.builder()
				.claims()
				.add(claims)
				.subject(userName)
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + 60 * 60 * 30))//30 mins
				.and()
				.signWith(getKey())
				.compact();
				
		
	}
	//Decode secret key
	private Key getKey() {
		
		byte[] keyBytes=Decoders.BASE64.decode(secretKey);//convert String into byte array
		return Keys.hmacShaKeyFor(keyBytes);
	}
	//extract the user name from jwt token
	public String extractUserName(String token)
	{
			
		return extractClaim(token,Claims::getSubject);
	}
	//Generic claim extractor
	private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
        final Claims claims = extractAllClaims(token);
        return claimResolver.apply(claims);
    }
	// ✅ Parse JWT claims
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith((SecretKey)getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // ✅ Check token expiration
    private boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }
    /*private boolean isTokenExpired(String token)
    {
    	return extractExpiration(token).before(new Date());
    }
    private Date extractExpiration(String token)
    {
    	return extractClaim(token, Claims::getExpiration);
    }
*/
    // ✅ Validate token with Spring Security user
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = extractUserName(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }
}


