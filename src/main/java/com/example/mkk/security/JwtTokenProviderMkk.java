package com.example.mkk.security;

import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import com.auth0.jwt.exceptions.TokenExpiredException;
import com.auth0.jwt.interfaces.DecodedJWT;


@Component
public class JwtTokenProviderMkk {

	@Value("${mkkApp.secret}")
	private String APP_SECRET;
	
	@Value("${mkkApp.expires.in}")
	private long EXPIRES_IN;
	
	public String generateJwtToken(Authentication auth) {
		JwtUserDetailsMkk userDetailsMkk = (JwtUserDetailsMkk) auth.getPrincipal();
		Date expireDate = new Date(System.currentTimeMillis() + EXPIRES_IN);
		String role = userDetailsMkk.getAuthorities().stream()
                .findFirst()
                .map(authItem -> authItem.getAuthority())
                .orElse("USER");
		return JWT.create()
		        .withSubject(Long.toString(userDetailsMkk.getId()))
		        .withClaim("role", role)
		        .withIssuedAt(new Date())
		        .withExpiresAt(expireDate)
		        .sign(Algorithm.HMAC512(APP_SECRET));
	}
	
	public String generateJwtTokenByUserId(Long userId) {
		Date expireDate = new Date(System.currentTimeMillis() + EXPIRES_IN);
		return JWT.create()
		         .withSubject(String.valueOf(userId))
		         .withIssuedAt(new Date())
		         .withExpiresAt(expireDate)
		         .sign(Algorithm.HMAC512(APP_SECRET));
		
	}
	public Long getUserIdFromJwt(String token) {
	    JWTVerifier verifier = JWT.require(Algorithm.HMAC512(APP_SECRET)).build();
	    DecodedJWT decodedJWT = verifier.verify(token);
	    return Long.parseLong(decodedJWT.getSubject());
	}

	public boolean validateToken(String token) {
	    try {
	        JWTVerifier verifier = JWT.require(Algorithm.HMAC512(APP_SECRET)).build();
	        verifier.verify(token); 
	        return true;
	    } catch (SignatureVerificationException e) {
            return false;
        } catch (TokenExpiredException e) {
            return false;
        } catch (JWTDecodeException e) {
            return false;
        } catch (IllegalArgumentException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
	}

}
