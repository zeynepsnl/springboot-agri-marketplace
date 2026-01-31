package com.example.mkk.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mkk.model.UserMkk;
import com.example.mkk.service.UserServiceMkk;

//The purpose of this class is to handle HTTP request (CRUD)

@RestController //Spring MVC(Model, View and Controller), it combines @Controller and @ResponseBody
@CrossOrigin(origins = "http://localhost:5174")
@RequestMapping("/users")//it will be mapped to this URL.

public class UserControllerMkk {

	private UserServiceMkk userServiceMkk;
	
	//Dependency injection
	public UserControllerMkk(UserServiceMkk userServiceMkk) {
		this.userServiceMkk = userServiceMkk;
	}
	
	@GetMapping
	//returns a list all users
	public List<UserMkk> getAllUsers(){
		return userServiceMkk.getAllUsers();
	}
	
	//HTTP GET request
	@PostMapping
	//Create new user
	public UserMkk createUser(@RequestBody UserMkk newUser) {
		return userServiceMkk.saveOneUser(newUser);
	}
	
	//HTTP Post request
	@GetMapping("/{userId}")
	public UserMkk getOneUser(@PathVariable Long userId) { //Retrieves a single user by their ID
		return userServiceMkk.getOneUser(userId);
	}
	
	//HTTP PUT request
	//it updates the user
	@PutMapping("/{userId}")
	public UserMkk updateOneUser(@PathVariable Long userId, @RequestBody UserMkk newUser) {
	    return userServiceMkk.updateOneUser(userId, newUser);
	}
	
	//HTTP DELETE request
	@DeleteMapping("/{userId}")
	public void deleteOneUser(@PathVariable Long userId) {
		userServiceMkk.deleteById(userId);
	}
	/*@PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestMkk loginRequestMkk) {
        UserMkk user = userServiceMkk.getUserByEmail(loginRequestMkk.getEmail());
        if (user != null && user.getPassword().equals(loginRequestMkk.getPassword())) {
            return ResponseEntity.ok("Login successful");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }
    }*/
	
}
