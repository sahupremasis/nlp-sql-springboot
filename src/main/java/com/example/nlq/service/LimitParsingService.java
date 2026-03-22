package com.example.nlq.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class LimitParsingService {

    private final int defaultMaxRows;

    public LimitParsingService(@Value("${app.nlq.default-max-rows:100}") int defaultMaxRows) {
        this.defaultMaxRows = defaultMaxRows;
    }

    public int resolveLimit(String normalizedQuery) {
        Pattern pattern = Pattern.compile("(?:top|first) (\\d+)");
        Matcher matcher = pattern.matcher(normalizedQuery);
        if (matcher.find()) {
            int requested = Integer.parseInt(matcher.group(1));
            return Math.min(requested, defaultMaxRows);
        }
        return defaultMaxRows;
    }
}
