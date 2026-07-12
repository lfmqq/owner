package com.example.monolith.database;

import com.example.monolith.mapper.DatabaseStatusMapper;
import com.example.monolith.model.DatabaseStatusRow;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DatabaseStatusController {

    private final DatabaseStatusMapper databaseStatusMapper;
    private final String databaseUsername;

    public DatabaseStatusController(
            DatabaseStatusMapper databaseStatusMapper,
            @Value("${spring.datasource.username:}") String databaseUsername) {
        this.databaseStatusMapper = databaseStatusMapper;
        this.databaseUsername = databaseUsername;
    }

    @GetMapping("/api/db/status")
    public DatabaseStatusResponse status() {
        if (!StringUtils.hasText(databaseUsername)) {
            return new DatabaseStatusResponse(false, null, null, "Database username is not configured.");
        }

        try {
            DatabaseStatusRow row = databaseStatusMapper.selectStatus();
            return new DatabaseStatusResponse(true, row.getDatabaseName(), row.getDatabaseVersion(), null);
        } catch (RuntimeException ex) {
            return new DatabaseStatusResponse(false, null, null, rootMessage(ex));
        }
    }

    private String rootMessage(Throwable throwable) {
        Throwable current = throwable;
        while (current.getCause() != null) {
            current = current.getCause();
        }
        return current.getMessage();
    }

    public record DatabaseStatusResponse(
            boolean connected,
            String databaseName,
            String databaseVersion,
            String error) {
    }
}
