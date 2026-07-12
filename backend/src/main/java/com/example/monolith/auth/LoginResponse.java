package com.example.monolith.auth;

public record LoginResponse(boolean success, String message, String token, UserProfile user) {

    public static LoginResponse success(String token, UserProfile user) {
        return new LoginResponse(true, "Login successful.", token, user);
    }

    public static LoginResponse failure(String message) {
        return new LoginResponse(false, message, null, null);
    }
}
