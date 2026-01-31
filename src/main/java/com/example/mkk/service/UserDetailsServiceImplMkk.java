package com.example.mkk.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.mkk.model.UserMkk;
import com.example.mkk.repositories.UserRepositoryMkk;
import com.example.mkk.security.JwtUserDetailsMkk;

@Service
public class UserDetailsServiceImplMkk implements UserDetailsService {

	private UserRepositoryMkk userRepositoryMkk; 
	
	public UserDetailsServiceImplMkk(UserRepositoryMkk userRepositoryMkk) {
		this.userRepositoryMkk = userRepositoryMkk;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		UserMkk user = userRepositoryMkk.findByEmail(email);
		return JwtUserDetailsMkk.create(user);
	}
    
	public UserDetails loadUserById(Long id) {
		UserMkk user = userRepositoryMkk.findById(id).get();
		return JwtUserDetailsMkk.create(user);
	}
}
