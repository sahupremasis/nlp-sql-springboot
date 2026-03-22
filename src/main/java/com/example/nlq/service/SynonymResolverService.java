package com.example.nlq.service;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class SynonymResolverService {

    private final Map<String, String> tableSynonyms;

    public SynonymResolverService(Map<String, String> tableSynonyms) {
        this.tableSynonyms = tableSynonyms;
    }

    public String resolveMainTable(String normalizedQuery) {
        for (Map.Entry<String, String> entry : tableSynonyms.entrySet()) {
            if (normalizedQuery.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }

    public String aliasFor(String table) {
        return switch (table) {
            case "Student" -> "s";
            case "Teacher" -> "t";
            case "Departments" -> "d";
            default -> "x";
        };
    }
}
