package com.example.mkk.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.mkk.model.RoleMkk;
import com.example.mkk.model.UserMkk;
import com.example.mkk.repositories.RoleRepositoryMkk;
import com.example.mkk.repositories.UserRepositoryMkk;

@Service
public class UserServiceImplMkk implements UserServiceMkk {
	
	UserRepositoryMkk userRepositoryMkk;
	private final RoleRepositoryMkk roleRepositoryMkk;
	
	public UserServiceImplMkk (UserRepositoryMkk userRepositoryMkk, RoleRepositoryMkk roleRepositoryMkk) {
		this.userRepositoryMkk = userRepositoryMkk;
		this.roleRepositoryMkk = roleRepositoryMkk;
	}
	//returns a list all users
	@Override
	public List<UserMkk> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepositoryMkk.findAll();
	}
	//Create new user
	@Override
	public UserMkk saveOneUser(UserMkk newUser) {
		// TODO Auto-generated method stub
		return userRepositoryMkk.save(newUser);
	}

	//Retrieves a single user by their ID
	@Override
	public UserMkk getOneUser(Long userId) {
		// TODO Auto-generated method stub
		return userRepositoryMkk.findById(userId).orElse(null);
	}
	//it updates the user
	@Override
	public UserMkk updateOneUser(Long userId, UserMkk newUser) {
		// TODO Auto-generated method stub
		Optional<UserMkk> user = userRepositoryMkk.findById(userId);
	    if(user.isPresent()) {//Did you find it?
	    	UserMkk foundUser = user.get();
	    	foundUser.setUsername(newUser.getUsername()); //update user name
	    	foundUser.setPassword(newUser.getPassword()); //update password
	    	
	    	 if (newUser.getRoles() != null) {
	                List<RoleMkk> updatedRoles = new ArrayList<>();
	                for (RoleMkk role : newUser.getRoles()) {
	                    String roleName = role.getName();
	                    if (roleName.equals("FARMER") || roleName.equals("USER")) {
	                        RoleMkk dbRole = roleRepositoryMkk.findByName(roleName);
	                        if (dbRole != null) {
	                            updatedRoles.add(dbRole);
	                        }
	                    } else {
	                        System.out.println("Güncelleme sırasında izin verilmeyen rol: " + roleName);
	                    }
	                }
	                foundUser.setRoles(updatedRoles);
	            }
	    	
	    	userRepositoryMkk.save(foundUser);
	    	return foundUser;
	    }
	    	else
	    		return null;
	}
	//it deletes the user
	@Override
	public void deleteById(Long userId) {
		// TODO Auto-generated method stub
		userRepositoryMkk.deleteById(userId);
	}
	@Override
	public UserMkk getUserByEmail(String email) {
		return userRepositoryMkk.findByEmail(email);
	}
	
}
