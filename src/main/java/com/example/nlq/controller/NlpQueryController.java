package com.example.nlq.controller;

import com.example.nlq.dto.QueryRequest;
import com.example.nlq.dto.QueryResponse;
import com.example.nlq.model.SqlQuery;
import com.example.nlq.service.NlpQueryService;
import com.example.nlq.service.QueryExecutionService;
import com.example.nlq.service.SqlTemplateService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/nlp-query")
public class NlpQueryController {

    private final NlpQueryService nlpQueryService;
    private final SqlTemplateService sqlTemplateService;
    private final QueryExecutionService queryExecutionService;

    public NlpQueryController(
            NlpQueryService nlpQueryService,
            SqlTemplateService sqlTemplateService,
            QueryExecutionService queryExecutionService
    ) {
        this.nlpQueryService = nlpQueryService;
        this.sqlTemplateService = sqlTemplateService;
        this.queryExecutionService = queryExecutionService;
    }

    @PostMapping
    public QueryResponse execute(@Valid @RequestBody QueryRequest request) {
        var parsed = nlpQueryService.parse(request.question());
        SqlQuery sqlQuery = sqlTemplateService.build(parsed);
        List<Map<String, Object>> rows = queryExecutionService.execute(sqlQuery);

        return new QueryResponse(
                request.question(),
                parsed.getNormalizedQuestion(),
                parsed.getIntent().name(),
                parsed.getBaseTable(),
                sqlQuery.sql(),
                sqlQuery.params(),
                rows
        );
    }
}
