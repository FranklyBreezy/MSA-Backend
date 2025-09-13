package com.squareshop.user_service.dto;

import java.util.Set;

public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long expiresInMs;
    private String username;
    private Set<String> roles;

    public JwtResponse() {}

    public JwtResponse(String token, Long expiresInMs, String username, Set<String> roles) {
        this.token = token;
        this.expiresInMs = expiresInMs;
        this.username = username;
        this.roles = roles;
    }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Long getExpiresInMs() { return expiresInMs; }
    public void setExpiresInMs(Long expiresInMs) { this.expiresInMs = expiresInMs; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public Set<String> getRoles() { return roles; }
    public void setRoles(Set<String> roles) { this.roles = roles; }
}

