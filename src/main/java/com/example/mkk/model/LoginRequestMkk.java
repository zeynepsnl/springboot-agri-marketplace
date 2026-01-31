package com.example.mkk.model;

public class LoginRequestMkk {
	
	private String email;
    private String password;
    private String role;
    private String username;

    //Did not use the @table annotation because this is temporary variables. Only used them on log-In page.
    //Constructors
    public LoginRequestMkk() {}

    public LoginRequestMkk(String email, String password, String role, String username) {
    	this.email = email;
        this.password = password;
        this.role = role;
        this.username = username;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

	public String getRole() {
        return role;
		
	}
	public void setRole(String role) {
	    this.role = role;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}
	


}
