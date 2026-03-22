package com.example.nlq.service;

import com.example.nlq.model.ParsedQuery;
import org.springframework.stereotype.Service;

@Service
public class NlpQueryService {

    private final QueryNormalizer queryNormalizer;
    private final IntentDetectionService intentDetectionService;
    private final SynonymResolverService synonymResolverService;
    private final FilterParsingService filterParsingService;
    private final JoinResolverService joinResolverService;
    private final LimitParsingService limitParsingService;

    public NlpQueryService(
            QueryNormalizer queryNormalizer,
            IntentDetectionService intentDetectionService,
            SynonymResolverService synonymResolverService,
            FilterParsingService filterParsingService,
            JoinResolverService joinResolverService,
            LimitParsingService limitParsingService
    ) {
        this.queryNormalizer = queryNormalizer;
        this.intentDetectionService = intentDetectionService;
        this.synonymResolverService = synonymResolverService;
        this.filterParsingService = filterParsingService;
        this.joinResolverService = joinResolverService;
        this.limitParsingService = limitParsingService;
    }

    public ParsedQuery parse(String question) {
        String normalized = queryNormalizer.normalize(question);

        ParsedQuery parsed = new ParsedQuery();
        parsed.setNormalizedQuestion(normalized);
        parsed.setIntent(intentDetectionService.detectIntent(normalized));
        parsed.setLimit(limitParsingService.resolveLimit(normalized));

        String baseTable = synonymResolverService.resolveMainTable(normalized);
        if (baseTable == null) {
            throw new IllegalArgumentException("Could not identify main table. Try mentioning student, teacher, or department.");
        }

        parsed.setBaseTable(baseTable);
        parsed.setBaseAlias(synonymResolverService.aliasFor(baseTable));
        parsed.getFilters().addAll(filterParsingService.parseFilters(normalized, baseTable));
        parsed.getJoins().addAll(joinResolverService.resolveJoins(baseTable, parsed.getFilters()));

        return parsed;
    }
}
