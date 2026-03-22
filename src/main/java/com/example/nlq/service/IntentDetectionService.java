package com.example.nlq.service;

import com.example.nlq.model.QueryIntent;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class IntentDetectionService {

    private final Map<String, String> intentKeywords;

    public IntentDetectionService(Map<String, String> intentKeywords) {
        this.intentKeywords = intentKeywords;
    }

    public QueryIntent detectIntent(String normalizedQuery) {
        if (normalizedQuery.contains(" by department") &&
                (normalizedQuery.startsWith("count") || normalizedQuery.contains("how many"))) {
            return QueryIntent.GROUP_COUNT;
        }

        if (normalizedQuery.contains("how many") || normalizedQuery.startsWith("count ")) {
            return QueryIntent.COUNT;
        }

        for (Map.Entry<String, String> entry : intentKeywords.entrySet()) {
            if (normalizedQuery.contains(entry.getKey())) {
                return QueryIntent.valueOf(entry.getValue());
            }
        }

        return QueryIntent.LIST;
    }
}
