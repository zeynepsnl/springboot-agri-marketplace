package com.example.mkk.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mkk.model.LoginRequestMkk;
import com.example.mkk.model.RoleMkk;
import com.example.mkk.model.UserMkk;
import com.example.mkk.repositories.RoleRepositoryMkk;
import com.example.mkk.responses.AuthResponseMkk;
import com.example.mkk.security.JwtTokenProviderMkk;
import com.example.mkk.service.UserServiceMkk;

@RestController
@RequestMapping("/auth")
public class AuthControllerMkk {


    private AuthenticationManager authenticationManager;
	
	private JwtTokenProviderMkk jwtTokenProviderMkk;
	
	private UserServiceMkk userServiceMkk;
	
	private PasswordEncoder passwordEncoder;
	
	private RoleRepositoryMkk roleRepositoryMkk;
	
	public AuthControllerMkk(AuthenticationManager authenticationManager, JwtTokenProviderMkk jwtTokenProviderMkk,
			UserServiceMkk userServiceMkk, PasswordEncoder passwordEncoder, RoleRepositoryMkk roleRepositoryMkk) {
		super();
		this.authenticationManager = authenticationManager;
		this.jwtTokenProviderMkk = jwtTokenProviderMkk;
		this.userServiceMkk = userServiceMkk;
		this.passwordEncoder = passwordEncoder;
		this.roleRepositoryMkk = roleRepositoryMkk;
	}

	@PostMapping("/login")
	public AuthResponseMkk login(@RequestBody LoginRequestMkk loginRequest) {
		UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword());
		Authentication auth = authenticationManager.authenticate(authToken);
		SecurityContextHolder.getContext().setAuthentication(auth);
		String jwtToken = jwtTokenProviderMkk.generateJwtToken(auth);
        UserMkk user = userServiceMkk.getUserByEmail(loginRequest.getEmail());
		String role = user.getRoles().get(0).getName();
        AuthResponseMkk authResponseMkk = new AuthResponseMkk();
        authResponseMkk.setAccessToken(jwtToken);
        authResponseMkk.setUserId(user.getId());
        authResponseMkk.setMessage("Login successful");
        authResponseMkk.setRole(role);
        authResponseMkk.setUsername(user.getUsername());
		return authResponseMkk;
	}
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponseMkk> register(@RequestBody LoginRequestMkk registerRequest) {
		AuthResponseMkk authResponseMkk = new AuthResponseMkk();	
		if(userServiceMkk.getUserByEmail(registerRequest.getEmail()) != null) {
			authResponseMkk.setMessage("Email already in use");
			return new ResponseEntity<>(authResponseMkk, HttpStatus.BAD_REQUEST);
		}
		
		UserMkk user = new UserMkk();
		user.setEmail(registerRequest.getEmail());
		user.setUsername(registerRequest.getUsername());
		user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
		
	    String selectedRole = registerRequest.getRole();
	    if (selectedRole != null && (selectedRole.equals("FARMER") || selectedRole.equals("USER"))) {
	        RoleMkk dbRole = roleRepositoryMkk.findByName(selectedRole);
	        if (dbRole == null) {
	        	 authResponseMkk.setMessage("Role not found in DB");
	             return new ResponseEntity<>(authResponseMkk, HttpStatus.BAD_REQUEST);
	        }
	        List<RoleMkk> roles = new ArrayList<>();
	        roles.add(dbRole);
	        user.setRoles(roles);
	    } else {
	    	authResponseMkk.setMessage("Invalid role: choose 'FARMER' or 'USER'");
	        return new ResponseEntity<>(authResponseMkk, HttpStatus.BAD_REQUEST);
	    }

		userServiceMkk.saveOneUser(user);
		authResponseMkk.setMessage("User successfully registered");
	    return new ResponseEntity<>(authResponseMkk, HttpStatus.CREATED);	
	}
	
		
}
