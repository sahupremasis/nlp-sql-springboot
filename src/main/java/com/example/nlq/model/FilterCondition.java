package com.example.nlq.model;

public record FilterCondition(
        String table,
        String column,
        String operator,
        Object value
) {
}
