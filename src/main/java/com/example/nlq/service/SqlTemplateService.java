package com.example.nlq.service;

import com.example.nlq.model.FilterCondition;
import com.example.nlq.model.JoinDefinition;
import com.example.nlq.model.ParsedQuery;
import com.example.nlq.model.SqlQuery;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SqlTemplateService {

    public SqlQuery build(ParsedQuery parsed) {
        return switch (parsed.getIntent()) {
            case LIST -> buildListQuery(parsed);
            case COUNT -> buildCountQuery(parsed);
            case GROUP_COUNT -> buildGroupCountByDepartmentQuery(parsed);
            default -> throw new IllegalArgumentException("Unsupported intent");
        };
    }

    private SqlQuery buildListQuery(ParsedQuery parsed) {
        StringBuilder sql = new StringBuilder();
        List<Object> params = new ArrayList<>();

        sql.append("SELECT TOP ").append(parsed.getLimit()).append(" ")
                .append(parsed.getBaseAlias()).append(".* ")
                .append("FROM ").append(parsed.getBaseTable()).append(" ").append(parsed.getBaseAlias()).append(" ");

        appendJoins(sql, parsed.getJoins());
        appendWhere(sql, params, parsed.getFilters(), parsed.getBaseAlias());

        return new SqlQuery(sql.toString(), params);
    }

    private SqlQuery buildCountQuery(ParsedQuery parsed) {
        StringBuilder sql = new StringBuilder();
        List<Object> params = new ArrayList<>();

        sql.append("SELECT COUNT(*) AS total ")
                .append("FROM ").append(parsed.getBaseTable()).append(" ").append(parsed.getBaseAlias()).append(" ");

        appendJoins(sql, parsed.getJoins());
        appendWhere(sql, params, parsed.getFilters(), parsed.getBaseAlias());

        return new SqlQuery(sql.toString(), params);
    }

    private SqlQuery buildGroupCountByDepartmentQuery(ParsedQuery parsed) {
        StringBuilder sql = new StringBuilder();
        List<Object> params = new ArrayList<>();

        boolean hasDepartmentJoin = parsed.getJoins().stream()
                .anyMatch(j -> "Departments".equalsIgnoreCase(j.rightTable()));

        if (!hasDepartmentJoin) {
            if ("Teacher".equalsIgnoreCase(parsed.getBaseTable())) {
                parsed.getJoins().add(new JoinDefinition("Teacher", "t", "department_id", "Departments", "d", "id"));
            } else if ("Student".equalsIgnoreCase(parsed.getBaseTable())) {
                parsed.getJoins().add(new JoinDefinition("Student", "s", "department_id", "Departments", "d", "id"));
            } else {
                throw new IllegalArgumentException("Grouping by department is supported only for Student or Teacher");
            }
        }

        sql.append("SELECT d.department_name, COUNT(*) AS total ")
                .append("FROM ").append(parsed.getBaseTable()).append(" ").append(parsed.getBaseAlias()).append(" ");

        appendJoins(sql, parsed.getJoins());
        appendWhere(sql, params, parsed.getFilters(), parsed.getBaseAlias());
        sql.append(" GROUP BY d.department_name ORDER BY total DESC");

        return new SqlQuery(sql.toString(), params);
    }

    private void appendJoins(StringBuilder sql, List<JoinDefinition> joins) {
        for (JoinDefinition join : joins) {
            sql.append("JOIN ").append(join.rightTable()).append(" ").append(join.rightAlias())
                    .append(" ON ")
                    .append(join.leftAlias()).append(".").append(join.leftColumn())
                    .append(" = ")
                    .append(join.rightAlias()).append(".").append(join.rightColumn())
                    .append(" ");
        }
    }

    private void appendWhere(StringBuilder sql, List<Object> params, List<FilterCondition> filters, String baseAlias) {
        if (filters == null || filters.isEmpty()) {
            return;
        }

        sql.append("WHERE ");
        for (int i = 0; i < filters.size(); i++) {
            if (i > 0) {
                sql.append(" AND ");
            }

            FilterCondition filter = filters.get(i);
            String alias = aliasForTable(filter.table(), baseAlias);
            sql.append(alias).append(".").append(filter.column()).append(" ").append(filter.operator()).append(" ?");
            params.add(filter.value());
        }
    }

    private String aliasForTable(String table, String baseAlias) {
        return switch (table) {
            case "Departments" -> "d";
            case "Teacher" -> "t";
            case "Student" -> "s";
            default -> baseAlias;
        };
    }
}
