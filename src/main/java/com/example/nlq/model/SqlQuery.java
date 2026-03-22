package com.example.nlq.model;

import java.util.List;

public record SqlQuery(String sql, List<Object> params) {
}
