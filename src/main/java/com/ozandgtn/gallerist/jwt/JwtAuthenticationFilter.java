package com.ozandgtn.gallerist.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ozandgtn.gallerist.exception.BaseException;
import com.ozandgtn.gallerist.exception.ErorrMessage;
import com.ozandgtn.gallerist.exception.MessageType;

import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private UserDetailsService userDetailsService;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, 
			HttpServletResponse response, 
			FilterChain filterChain)
			throws ServletException, IOException {
		
		String header = request.getHeader("Authorization");
		if (header==null) {
			filterChain.doFilter(request, response);
			return;
		}
		String token;
		String username;
		
		header = request.getHeader("Authorization");
	
		if (header == null || !header.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		token = header.substring(7);
		try {
		username = jwtService.getUsernameByTokenString(token);
		if (username != null && SecurityContextHolder.getContext().getAuthentication()==null) {
			UserDetails userDetails = userDetailsService.loadUserByUsername(username);
			if (userDetails != null &&  jwtService.isTokenExpire(token)) {
				UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(username, null , userDetails.getAuthorities());
				authenticationToken.setDetails(userDetails);
				SecurityContextHolder.getContext().setAuthentication(authenticationToken);
			}
		}
		}catch (ExpiredJwtException expiredJwtException) {
			throw new BaseException(new ErorrMessage(MessageType.TOKEN_IS_EXPIRED , token));
		}catch (Exception e) {
			System.out.println("GENEL BİR HATA OLUŞTU  "  + e.getMessage());
		}
	
	
	
		filterChain.doFilter(request, response);
	
	
	
	
	}
	
	

}
