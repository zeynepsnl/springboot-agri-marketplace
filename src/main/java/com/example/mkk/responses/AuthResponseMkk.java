package com.example.mkk.responses;

public class AuthResponseMkk {

	private String message;
    private Long userId;
    private String accessToken;
    private String role;
    private String username;

    public AuthResponseMkk() {}

    public AuthResponseMkk(String message, Long userId, String accessToken, String role, String username) {
        this.message = message;
        this.userId = userId;
        this.accessToken = accessToken;
        this.role = role;
        this.username = username;
    }

    // Getters and setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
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
