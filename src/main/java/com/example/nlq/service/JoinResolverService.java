package com.example.nlq.service;

import com.example.nlq.model.FilterCondition;
import com.example.nlq.model.JoinDefinition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class JoinResolverService {

    public List<JoinDefinition> resolveJoins(String baseTable, List<FilterCondition> filters) {
        List<JoinDefinition> joins = new ArrayList<>();

        boolean needsDepartmentJoin = filters.stream()
                .anyMatch(f -> "Departments".equalsIgnoreCase(f.table()));

        if (needsDepartmentJoin && "Teacher".equalsIgnoreCase(baseTable)) {
            joins.add(new JoinDefinition("Teacher", "t", "department_id", "Departments", "d", "id"));
        }

        if (needsDepartmentJoin && "Student".equalsIgnoreCase(baseTable)) {
            joins.add(new JoinDefinition("Student", "s", "department_id", "Departments", "d", "id"));
        }

        return joins;
    }
}
