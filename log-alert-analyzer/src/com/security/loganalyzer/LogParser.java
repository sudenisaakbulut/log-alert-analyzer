package com.security.loganalyzer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class LogParser {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public LogEntry parseLine(String line) {
        if (line == null || line.isBlank()) {
            return null;
        }

        String[] parts = line.split("\\|");
        if (parts.length != 5) {
            return null;
        }

        try {
            LocalDateTime timestamp = LocalDateTime.parse(parts[0].trim(), FORMATTER);
            String ipAddress = parts[1].trim();
            String method = parts[2].trim();
            String path = parts[3].trim();
            int statusCode = Integer.parseInt(parts[4].trim());

            return new LogEntry(timestamp, ipAddress, method, path, statusCode);
        } catch (DateTimeParseException | NumberFormatException e) {
            return null;
        }
    }
}