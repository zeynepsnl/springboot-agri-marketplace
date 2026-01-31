package com.example.mkk.service;
import java.util.List;

import com.example.mkk.model.UserMkk;

public interface UserServiceMkk {
	
     List<UserMkk> getAllUsers();
     UserMkk saveOneUser(UserMkk newUser);
     UserMkk getOneUser(Long userId);
     UserMkk updateOneUser(Long userId, UserMkk newUser);
     void deleteById(Long userId);
	 UserMkk getUserByEmail(String email);
}
