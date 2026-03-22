package com.example.nlq.service;

import com.example.nlq.model.FilterCondition;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class FilterParsingService {

    private final Set<String> departmentWords;

    public FilterParsingService(Set<String> departmentWords) {
        this.departmentWords = departmentWords;
    }

    public List<FilterCondition> parseFilters(String normalizedQuery, String baseTable) {
        List<FilterCondition> filters = new ArrayList<>();

        extractDepartmentFilter(normalizedQuery).ifPresent(filters::add);
        extractAgeGreaterThanFilter(normalizedQuery, baseTable).ifPresent(filters::add);
        extractAgeLessThanFilter(normalizedQuery, baseTable).ifPresent(filters::add);
        extractSubjectFilter(normalizedQuery).ifPresent(filters::add);

        return filters;
    }

    private Optional<FilterCondition> extractDepartmentFilter(String query) {
        Pattern[] patterns = new Pattern[] {
                Pattern.compile("in ([a-z0-9 ]+?) (department|dept)"),
                Pattern.compile("from ([a-z0-9 ]+?) (department|dept)")
        };

        for (Pattern pattern : patterns) {
            Matcher matcher = pattern.matcher(query);
            if (matcher.find()) {
                String deptName = matcher.group(1).trim();
                if (!deptName.isBlank()) {
                    return Optional.of(new FilterCondition("Departments", "department_name", "=", deptName));
                }
            }
        }

        return Optional.empty();
    }

    private Optional<FilterCondition> extractAgeGreaterThanFilter(String query, String baseTable) {
        Pattern[] patterns = new Pattern[] {
                Pattern.compile("older than (\\d+)"),
                Pattern.compile("age greater than (\\d+)"),
                Pattern.compile("age more than (\\d+)")
        };
        return extractNumericFilter(patterns, baseTable, ">", query);
    }

    private Optional<FilterCondition> extractAgeLessThanFilter(String query, String baseTable) {
        Pattern[] patterns = new Pattern[] {
                Pattern.compile("younger than (\\d+)"),
                Pattern.compile("age less than (\\d+)"),
                Pattern.compile("age below (\\d+)")
        };
        return extractNumericFilter(patterns, baseTable, "<", query);
    }

    private Optional<FilterCondition> extractNumericFilter(Pattern[] patterns, String baseTable, String operator, String query) {
        for (Pattern pattern : patterns) {
            Matcher matcher = pattern.matcher(query);
            if (matcher.find()) {
                return Optional.of(new FilterCondition(baseTable, "age", operator, Integer.parseInt(matcher.group(1))));
            }
        }
        return Optional.empty();
    }

    private Optional<FilterCondition> extractSubjectFilter(String query) {
        Pattern pattern = Pattern.compile("subject ([a-z0-9 ]+)");
        Matcher matcher = pattern.matcher(query);
        if (matcher.find()) {
            String subject = matcher.group(1).trim();
            if (!subject.isBlank()) {
                return Optional.of(new FilterCondition("Teacher", "subject", "=", subject));
            }
        }
        return Optional.empty();
    }
}
