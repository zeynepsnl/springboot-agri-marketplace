package com.example.mkk.security;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.mkk.service.UserDetailsServiceImplMkk;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilterMkk extends OncePerRequestFilter {

    @Autowired
    private JwtTokenProviderMkk jwtTokenProvider;

    @Autowired
    private UserDetailsServiceImplMkk userDetailsService;
	

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		System.out.println("Authorization Header: " + request.getHeader("Authorization"));
		try {
            String jwtToken = extractJwtFromRequest(request);
            System.out.println("Extracted Token: " + jwtToken);
            if (StringUtils.hasText(jwtToken) && jwtTokenProvider.validateToken(jwtToken)) {
            	System.out.println("Token is valid");
                Long userId = jwtTokenProvider.getUserIdFromJwt(jwtToken);
                System.out.println("User ID from token: " + userId);
                UserDetails user = userDetailsService.loadUserById(userId);
                
                if (user != null) {
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    System.out.println("Authentication set for user: " + user.getUsername());
                }
            }
        } catch (Exception e) {
            System.out.println("JWT authentication failed: " + e.getMessage());
        }
		filterChain.doFilter(request, response);
	}


	private String extractJwtFromRequest(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authorization");
		if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) 
			return bearerToken.substring(7);
		return null;
	}

}
