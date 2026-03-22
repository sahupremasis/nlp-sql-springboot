package com.example.nlq.model;

public record JoinDefinition(
        String leftTable,
        String leftAlias,
        String leftColumn,
        String rightTable,
        String rightAlias,
        String rightColumn
) {
}
