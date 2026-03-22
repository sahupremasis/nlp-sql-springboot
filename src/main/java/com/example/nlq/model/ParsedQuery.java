package com.example.nlq.model;

import java.util.ArrayList;
import java.util.List;

public class ParsedQuery {

    private String normalizedQuestion;
    private QueryIntent intent = QueryIntent.UNKNOWN;
    private String baseTable;
    private String baseAlias;
    private final List<String> selectColumns = new ArrayList<>();
    private final List<FilterCondition> filters = new ArrayList<>();
    private final List<JoinDefinition> joins = new ArrayList<>();
    private Integer limit = 100;

    public String getNormalizedQuestion() {
        return normalizedQuestion;
    }

    public void setNormalizedQuestion(String normalizedQuestion) {
        this.normalizedQuestion = normalizedQuestion;
    }

    public QueryIntent getIntent() {
        return intent;
    }

    public void setIntent(QueryIntent intent) {
        this.intent = intent;
    }

    public String getBaseTable() {
        return baseTable;
    }

    public void setBaseTable(String baseTable) {
        this.baseTable = baseTable;
    }

    public String getBaseAlias() {
        return baseAlias;
    }

    public void setBaseAlias(String baseAlias) {
        this.baseAlias = baseAlias;
    }

    public List<String> getSelectColumns() {
        return selectColumns;
    }

    public List<FilterCondition> getFilters() {
        return filters;
    }

    public List<JoinDefinition> getJoins() {
        return joins;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }
}
