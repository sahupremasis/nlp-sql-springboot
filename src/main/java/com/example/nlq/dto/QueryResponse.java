package com.example.nlq.dto;

import java.util.List;
import java.util.Map;

public record QueryResponse(
        String question,
        String normalizedQuestion,
        String detectedIntent,
        String baseTable,
        String sql,
        List<Object> params,
        List<Map<String, Object>> rows
) {
}
