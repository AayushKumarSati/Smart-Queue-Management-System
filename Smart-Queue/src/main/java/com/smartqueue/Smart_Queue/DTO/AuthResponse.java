package com.smartqueue.Smart_Queue.DTO;

public class AuthResponse {

    private String token;
    private String tokenType;
    private Long userId;
    private String userName;
    private String userEmail;
    private String role;

    public AuthResponse(){}

    public AuthResponse(String token, String tokenType, Long userId, String userName, String userEmail, String role) {
        this.token = token;
        this.tokenType = tokenType;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTokenType() {
        return tokenType;
    }

    public void setTokenType(String tokenType) {
        this.tokenType = tokenType;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
