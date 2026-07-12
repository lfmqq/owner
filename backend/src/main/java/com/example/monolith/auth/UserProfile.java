package com.example.monolith.auth;

import com.example.monolith.model.User;

public record UserProfile(Long id, String username, String nickname, String avatarUrl) {

    public static UserProfile from(User user) {
        return new UserProfile(user.getId(), user.getUsername(), user.getNickname(), user.getAvatarUrl());
    }
}
