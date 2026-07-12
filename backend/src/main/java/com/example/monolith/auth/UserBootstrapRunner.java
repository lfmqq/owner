package com.example.monolith.auth;

import com.example.monolith.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class UserBootstrapRunner implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(UserBootstrapRunner.class);

    private final UserMapper userMapper;
    private final boolean enabled;
    private final String username;
    private final String password;
    private final String nickname;

    public UserBootstrapRunner(
            UserMapper userMapper,
            @Value("${owner.auth.init-admin.enabled:true}") boolean enabled,
            @Value("${owner.auth.init-admin.username:admin}") String username,
            @Value("${owner.auth.init-admin.password:admin123}") String password,
            @Value("${owner.auth.init-admin.nickname:Owner Admin}") String nickname) {
        this.userMapper = userMapper;
        this.enabled = enabled;
        this.username = username;
        this.password = password;
        this.nickname = nickname;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!enabled || !StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            return;
        }

        try {
            if (userMapper.countUsers() > 0) {
                return;
            }

            userMapper.insertUser(username.trim(), password, nickname, null);
            log.info("Created initial admin user '{}'.", username);
        } catch (RuntimeException ex) {
            log.warn("Skipped initial admin user creation: {}", rootMessage(ex));
        }
    }

    private String rootMessage(Throwable throwable) {
        Throwable current = throwable;
        while (current.getCause() != null) {
            current = current.getCause();
        }
        return current.getMessage();
    }
}
