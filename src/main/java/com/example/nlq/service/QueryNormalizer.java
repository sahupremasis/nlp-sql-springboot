package com.example.nlq.service;

import org.springframework.stereotype.Service;

@Service
public class QueryNormalizer {

    public String normalize(String input) {
        if (input == null) {
            return "";
        }
        return input.toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }
}
