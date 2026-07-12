package com.example.monolith.auth;

import com.example.monolith.mapper.UserMapper;
import com.example.monolith.model.User;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class AuthService {

    private final UserMapper userMapper;
    private final TokenStore tokenStore;

    public AuthService(UserMapper userMapper, TokenStore tokenStore) {
        this.userMapper = userMapper;
        this.tokenStore = tokenStore;
    }

    public LoginResponse login(LoginRequest request) {
        String username = request == null ? null : request.username();
        String password = request == null ? null : request.password();

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new AuthException("Username and password are required.");
        }

        User user = userMapper.findByUsername(username.trim());
        if (user == null || !password.equals(user.getPassword())) {
            throw new AuthException("Invalid username or password.");
        }

        if (user.getStatus() == null || user.getStatus() != 1) {
            throw new AuthException("This account has been disabled.");
        }

        userMapper.updateLastLoginAt(user.getId());
        UserProfile profile = UserProfile.from(user);
        return LoginResponse.success(tokenStore.create(profile), profile);
    }
}
