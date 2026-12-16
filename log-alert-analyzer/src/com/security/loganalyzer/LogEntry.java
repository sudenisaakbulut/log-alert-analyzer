package com.security.loganalyzer;

import java.time.LocalDateTime;

public record LogEntry(
        LocalDateTime timestamp,
        String ipAddress,
        String method,
        String path,
        int statusCode
) {
}