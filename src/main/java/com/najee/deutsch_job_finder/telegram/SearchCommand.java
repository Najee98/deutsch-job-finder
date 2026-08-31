package com.najee.deutsch_job_finder.telegram;

public record SearchCommand(String keywords, String city) {

    public static SearchCommand parse(String text) {
        // "/search Java Spring Boot, Berlin" -> keywords + city
        String withoutCommand = text.replaceFirst("(?i)^/search\\s*", "").trim();
        String[] parts = withoutCommand.split(",", 2);

        if (parts.length < 2) {
            return null; // malformed — caller decides how to respond
        }

        return new SearchCommand(parts[0].trim(), parts[1].trim());
    }
}