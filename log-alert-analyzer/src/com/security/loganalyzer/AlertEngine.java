package com.security.loganalyzer;

public class AlertEngine {

    public String evaluateSeverity(LogEntry entry) {
        int status = entry.statusCode();
        String path = entry.path();

        if (status >= 500 || "/.env".equals(path)) {
            return "KRITIK";
        } else if (status == 401 || status == 403 || status == 404) {
            return "UYARI";
        } else {
            return "BILGI";
        }
    }
}