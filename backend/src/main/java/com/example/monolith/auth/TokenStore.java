package com.example.monolith.auth;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TokenStore {

    private final Map<String, Session> sessions = new ConcurrentHashMap<>();
    private final Duration tokenTtl;

    public TokenStore(@Value("${owner.auth.token-ttl-hours:8}") long tokenTtlHours) {
        this.tokenTtl = Duration.ofHours(tokenTtlHours);
    }

    public String create(UserProfile user) {
        String token = UUID.randomUUID().toString().replace("-", "");
        sessions.put(token, new Session(user, Instant.now().plus(tokenTtl)));
        return token;
    }

    public Optional<UserProfile> findUser(String authorizationHeader) {
        String token = bearerToken(authorizationHeader);
        if (token == null) {
            return Optional.empty();
        }

        Session session = sessions.get(token);
        if (session == null) {
            return Optional.empty();
        }

        if (session.expiresAt().isBefore(Instant.now())) {
            sessions.remove(token);
            return Optional.empty();
        }

        return Optional.of(session.user());
    }

    public void remove(String authorizationHeader) {
        String token = bearerToken(authorizationHeader);
        if (token != null) {
            sessions.remove(token);
        }
    }

    private String bearerToken(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return null;
        }

        String token = authorizationHeader.substring("Bearer ".length()).trim();
        return token.isEmpty() ? null : token;
    }

    private record Session(UserProfile user, Instant expiresAt) {
    }
}
