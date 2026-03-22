package com.example.nlq.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@Configuration
public class NlqDictionaryConfig {

    @Bean
    public Map<String, String> tableSynonyms() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("students", "Student");
        map.put("student", "Student");
        map.put("teachers", "Teacher");
        map.put("teacher", "Teacher");
        map.put("faculty", "Teacher");
        map.put("departments", "Departments");
        map.put("department", "Departments");
        map.put("dept", "Departments");
        return map;
    }

    @Bean
    public Map<String, String> intentKeywords() {
        Map<String, String> map = new LinkedHashMap<>();
        map.put("show", "LIST");
        map.put("list", "LIST");
        map.put("find", "LIST");
        map.put("display", "LIST");
        map.put("count", "COUNT");
        map.put("how many", "COUNT");
        return map;
    }

    @Bean
    public Set<String> departmentWords() {
        return Set.of("department", "departments", "dept");
    }
}
