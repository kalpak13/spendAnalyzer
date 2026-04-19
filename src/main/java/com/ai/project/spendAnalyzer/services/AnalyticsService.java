package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Entity.QueryObject;
import com.ai.project.spendAnalyzer.response.AnalyticsResponse;
import com.github.benmanes.caffeine.cache.Cache;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AnalyticsService {

    private final QueryMakerService makerService;
    private final QueryExecutionService executionService;
    @Autowired
    private Cache<String, AnalyticsResponse> analyticsCache;
    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(AnalyticsService.class);
    public AnalyticsService(QueryMakerService makerService,
                            QueryExecutionService executionService) {
        this.makerService = makerService;
        this.executionService = executionService;
    }

    // ================= MAIN ENTRY =================

    public AnalyticsResponse process(QueryObject queryObject) {

        queryObject.validate();
        String cacheKey = generateCacheKey(queryObject);

        //  Check cache
        AnalyticsResponse cached = analyticsCache.getIfPresent(cacheKey);
        if (cached != null) {
            logger.info("Cache HIT for key={}", cacheKey);
            return cached;
        }

        //  Execute logic
        AnalyticsResponse response;


        switch (queryObject.getMetric()) {

            case "TOTAL_SPEND":
            case "CATEGORY_BREAKDOWN":
            case "TOP_CATEGORIES":
                response  =  handleAggregation(queryObject);
                break;

            case "TREND":
                response = queryObject.isComparison()
                        ? handleTrendComparison(queryObject)
                        : handleTrend(queryObject);
                break;

            case "TRANSACTION_SEARCH":
                response = handleSearch(queryObject);
                break;

            case "ANOMALY":
            case "SUMMARY":
            case "SAVINGS_ADVICE":
                response = handleInsight(queryObject);
                break;

            default:
                throw new IllegalArgumentException("Unsupported metric: " + queryObject.getMetric());

        }
        if (shouldCache(queryObject)) {
            analyticsCache.put(cacheKey, response);
        }

        return response;
    }

    private boolean shouldCache(QueryObject q) {
        return !("TRANSACTION_SEARCH".equals(q.getMetric()) ||
                "ANOMALY".equals(q.getMetric()));
    }

    // ================= AGGREGATION =================

    private AnalyticsResponse handleAggregation(QueryObject queryObject) {

        String query = makerService.buildQuery(queryObject);

        List<Map<String, Object>> result = executionService.execute(query);

        return new AnalyticsResponse(
                queryObject.getMetric(),
                false,
                result,
                null,
                "Aggregation data fetched"
        );
    }

    // ================= TREND =================

    private AnalyticsResponse handleTrend(QueryObject queryObject) {

        if (queryObject.isComparison()) {
            return handleTrendComparison(queryObject);
        }

        String query = makerService.buildQuery(queryObject);
        List<Map<String, Object>> result = executionService.execute(query);

        return new AnalyticsResponse(
                "TREND",
                false,
                result,
                null,
                "Trend data fetched"
        );
    }

    // ================= TREND COMPARISON =================

    private AnalyticsResponse handleTrendComparison(QueryObject queryObject) {

        // Current period
        String currentQuery = makerService.buildQuery(queryObject);
        List<Map<String, Object>> currentData = executionService.execute(currentQuery);

        // Previous period (CLONE OBJECT)
        QueryObject compareObject = new QueryObject();
        copyBase(queryObject, compareObject);

        compareObject.setStartDate(queryObject.getCompareStartDate());
        compareObject.setEndDate(queryObject.getCompareEndDate());
        compareObject.setIsComparison(false);

        String compareQuery = makerService.buildQuery(compareObject);
        List<Map<String, Object>> compareData = executionService.execute(compareQuery);

        return new AnalyticsResponse(
                "TREND",
                true,
                currentData,
                compareData,
                "Trend comparison data fetched"
        );
    }

    // ================= SEARCH =================

    private AnalyticsResponse handleSearch(QueryObject queryObject) {

        String query = makerService.buildQuery(queryObject);
        List<Map<String, Object>> result = executionService.execute(query);

        return new AnalyticsResponse(
                "TRANSACTION_SEARCH",
                false,
                result,
                null,
                "Search results fetched"
        );
    }

    // ================= INSIGHT =================

    private AnalyticsResponse handleInsight(QueryObject queryObject) {

        String query = makerService.buildQuery(queryObject);
        List<Map<String, Object>> result = executionService.execute(query);


        return new AnalyticsResponse(
                queryObject.getMetric(),
                false,
                result,
                null,
                "Insight base data fetched"
        );
    }

    // ================= HELPER =================

    private void copyBase(QueryObject source, QueryObject target) {
        target.setMetric(source.getMetric());
        target.setQueryType(source.getQueryType());
        target.setCategory(source.getCategory());
        target.setTransactionType(source.getTransactionType());
        target.setTopN(source.getTopN());
        target.setMinAmount(source.getMinAmount());
        target.setMaxAmount(source.getMaxAmount());
    }
    private String generateCacheKey(QueryObject q) {
        return String.join("|",
                safe(q.getMetric()),
                safe(q.getStartDate()),
                safe(q.getEndDate()),
                safe(q.getCategory()),
                safe(q.getTransactionType()),
                safe(q.getIsComparison()),
                safe(q.getComparisonType()),
                safe(q.getMinAmount()),
                safe(q.getMaxAmount()),
                safe(q.getTopN())
        );
    }

    private String safe(Object obj) {
        return obj == null ? "null" : obj.toString().toLowerCase();
    }
}

