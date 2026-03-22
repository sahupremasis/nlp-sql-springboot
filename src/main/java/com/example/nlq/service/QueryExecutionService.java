package com.example.nlq.service;

import com.example.nlq.model.SqlQuery;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QueryExecutionService {

    private final JdbcTemplate jdbcTemplate;

    public QueryExecutionService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Map<String, Object>> execute(SqlQuery sqlQuery) {
        return jdbcTemplate.queryForList(sqlQuery.sql(), sqlQuery.params().toArray());
    }
}
