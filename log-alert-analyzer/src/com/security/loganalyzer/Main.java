package com.security.loganalyzer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {
        Path logPath = Path.of("sample.log");
        if (!Files.exists(logPath)) {
            logPath = Path.of("log-alert-analyzer", "sample.log");
        }

        LogParser parser = new LogParser();
        AlertEngine alertEngine = new AlertEngine();
        List<String> lines = Files.readAllLines(logPath);
        int parsedCount = 0;

        for (String line : lines) {
            LogEntry entry = parser.parseLine(line);
            if (entry != null) {
                parsedCount++;
                String severity = alertEngine.evaluateSeverity(entry);

                System.out.println("[" + severity + "] IP: " + entry.ipAddress()
                        + " | Yol: " + entry.path()
                        + " | Durum: " + entry.statusCode());
            }
        }

        System.out.println("Toplam islenen satir: " + parsedCount);
    }
}