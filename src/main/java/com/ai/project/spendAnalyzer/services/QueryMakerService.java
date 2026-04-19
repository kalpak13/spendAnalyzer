package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Entity.QueryObject;
import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class QueryMakerService {

    private static final Logger logger = org.slf4j.LoggerFactory.getLogger(QueryMakerService.class);

    // ================= ENTRY POINT =================

    public String buildQuery(QueryObject intent) {
        String query;
        switch (intent.getMetric()) {

            case "TOTAL_SPEND":
                query =  buildTotalSpendQuery(intent);
                break;

            case "CATEGORY_BREAKDOWN":
                query =  buildCategoryBreakdownQuery(intent);
                break;

            case "TOP_CATEGORIES":
                query =  buildTopCategoriesQuery(intent);
                break;

            case "TREND":
                if (intent.getIsComparison()) {
                    query =  buildTrendComparisonQuery(intent);
                } else {
                    query = buildTrendQuery(intent);
                }
                break;

            case "TRANSACTION_SEARCH":
                query =   buildTransactionSearchQuery(intent);
                break;

            case "ANOMALY":
                query =  buildAnomalyBaseQuery(intent);
                break;

            default:
                throw new IllegalArgumentException("Unsupported metric: " + intent.getMetric());
        }

        logger.info("Executing metric={} query={}", intent.getMetric(), query);
        return query;
    }

    // ================= TOTAL SPEND =================

    private String buildTotalSpendQuery(QueryObject intent) {
        return String.format("""
            SELECT SUM(amount_abs) as total
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
        """,
                getTxnType(intent),
                intent.getStartDate(),
                intent.getEndDate()
        );
    }

    // ================= CATEGORY BREAKDOWN =================

    private String buildCategoryBreakdownQuery(QueryObject intent) {
        return String.format("""
            SELECT 
                DATE_FORMAT(txn_date, '%%Y-%%m') as month,
                category,
                SUM(amount_abs) as total
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
            GROUP BY month, category
            ORDER BY month
        """,
                getTxnType(intent),
                intent.getStartDate(),
                intent.getEndDate()
        );
    }

    // ================= TOP CATEGORIES =================

    private String buildTopCategoriesQuery(QueryObject intent) {
        int limit = intent.getTopN() != null ? intent.getTopN() : 5;

        return String.format("""
            SELECT 
                category,
                SUM(amount_abs) as total
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
            GROUP BY category
            ORDER BY total DESC
            LIMIT %d
        """,
                getTxnType(intent),
                intent.getStartDate(),
                intent.getEndDate(),
                limit
        );
    }

    // ================= TREND =================

    private String buildTrendQuery(QueryObject intent) {
        return String.format("""
            SELECT 
                DATE_FORMAT(txn_date, '%%Y-%%m') as month,
                SUM(amount_abs) as total
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
            GROUP BY month
            ORDER BY month
        """,
                getTxnType(intent),
                intent.getStartDate(),
                intent.getEndDate()
        );
    }

    // ================= TREND COMPARISON =================

    private String buildTrendComparisonQuery(QueryObject intent) {

        return String.format("""
            SELECT 
                YEAR(txn_date) as year,
                MONTH(txn_date) as month,
                SUM(amount_abs) as total
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
            GROUP BY year, month
            ORDER BY year, month
        """,
                getTxnType(intent),
                intent.getCompareStartDate(),
                intent.getEndDate()
        );
    }

    // ================= TRANSACTION SEARCH =================

    private String buildTransactionSearchQuery(QueryObject intent) {

        StringBuilder query = new StringBuilder("""
            SELECT txn_date, category, amount_abs
            FROM transactions
            WHERE 1=1
        """);

        if (intent.getTransactionType() != null) {
            query.append(" AND transaction_type = '").append(intent.getTransactionType()).append("' ");
        }

        if (intent.getStartDate() != null && intent.getEndDate() != null) {
            query.append(" AND txn_date BETWEEN '")
                    .append(intent.getStartDate())
                    .append("' AND '")
                    .append(intent.getEndDate())
                    .append("' ");
        }

        if (intent.getMinAmount() != null) {
            query.append(" AND amount_abs >= ").append(intent.getMinAmount());
        }

        if (intent.getMaxAmount() != null) {
            query.append(" AND amount_abs <= ").append(intent.getMaxAmount());
        }

        return query.toString();
    }

    // ================= ANOMALY BASE =================

    private String buildAnomalyBaseQuery(QueryObject intent) {
        return String.format("""
            SELECT 
                category,
                AVG(amount_abs) as avg_amount,
                MAX(amount_abs) as max_amount,
                COUNT(*) as txn_count
            FROM transactions
            WHERE transaction_type = '%s'
              AND txn_date BETWEEN '%s' AND '%s'
            GROUP BY category
        """,
                getTxnType(intent),
                intent.getStartDate(),
                intent.getEndDate()
        );
    }

    // ================= HELPERS =================

    private String getTxnType(QueryObject intent) {
        return intent.getTransactionType() != null
                ? intent.getTransactionType()
                : "DEBIT";
    }
}

//package com.ai.project.spendAnalyzer.services;
//
//import com.ai.project.spendAnalyzer.Entity.QueryObject;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.util.Objects;
//
//@Service
//public class QueryMakerService {
//
//    private Logger logger = LoggerFactory.getLogger(QueryMakerService.class);
//    private String base ="SELECT DATE_FORMAT(t.txn_date, '%Y') as year, DATE_FORMAT(t.txn_date,'%m') AS month ";
//
//    private String CategorySum = ", SUM(CASE WHEN lower(t.category) =  '{category}' THEN t.amount_abs ELSE 0 END) AS {category} ";
//    private String CategoryMin =", MIN(CASE WHEN lower(t.category) =  '{category}' THEN t.amount_abs ELSE 0 END) AS {category} ";
//    private String CategoryMax =", MAX(CASE WHEN lower(t.category) =  '{category}' THEN t.amount_abs ELSE 0 END) AS {category} ";
//
//    private String fromTable= " FROM transactions t ";
//    private String debitTypeTrxn = " and t.transaction_type = 'DEBIT' ";
//    private String dateRange=" JOIN (\n" +
//        "    SELECT \n" +
//        "        MIN(txn_date) AS min_date,\n" +
//        "        MAX(txn_date) AS max_date\n" +
//        "    FROM transactions\n " +
//        ") bounds\n " +
//        " WHERE t.txn_date >= GREATEST(bounds.min_date, '{startDate}')\n " +
//        "  AND t.txn_date <= LEAST(bounds.max_date, '{endDate}') and t.transaction_type = 'DEBIT' ";
//
//    private String groupByYearMonth=" GROUP BY year,month ";
//
//    private String orderByMonth=" ORDER BY month ";
//
//    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//
//    public String getQuery(QueryObject queryObject){
//
//        StringBuilder sb = new StringBuilder();
//        sb.append(base);
//
//        if(Objects.equals(queryObject.getQueryType(), "Total")){
//            for(var cat: queryObject.getCategory()){
//                String result = CategorySum.replace("{category}", cat);
//                sb.append(result);
//            }
//        }else if(Objects.equals(queryObject.getMetric(), "Min")){
//
//            for(var cat: queryObject.getCategory()){
//                String result = CategoryMin.replace("{category}", cat);
//                sb.append(result);
//            }
//        }else {
//            for(var cat: queryObject.getCategory()){
//                String result = CategoryMax.replace("{category}", cat);
//                sb.append(result);
//            }
//        }
//
//        sb.append(fromTable);
//
//        if(!queryObject.getStartDate().toString().isEmpty() ||  !queryObject.getEndDate().toString().isEmpty()){
//            LocalDate start = parseDate(queryObject.getStartDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),true);
//            LocalDate end = parseDate(queryObject.getEndDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")),false);
//            assert start != null;
//            assert end != null;
//            String result = dateRange.replace("{startDate}", start.toString()).replace("{endDate}",end.toString());
//            sb.append(result);
//        }
//
//        sb.append(groupByYearMonth);
//        sb.append(orderByMonth);
//
//
//        return sb.toString();
//    }
//
//
//    public String getMinMaxQuery(QueryObject queryObject){
//
//        return "";
//    }
//
//
//
//    private LocalDate parseDate(String date, boolean isStart) {
//        try {
//            if ( date == null || date.isBlank()) {
//                logger.info(" date 1 : ",date);
//                if(isStart){
//                    return LocalDate.parse("2025-01-01", DATE_FORMAT);
//                }else{
//                    return  LocalDate.parse("9999-01-01", DATE_FORMAT);
//                }
//
//            }else {
//                logger.info(" date 2 : ",date);
//                return  LocalDate.parse(date.trim(), DATE_FORMAT);
//            }
//        } catch (Exception e) {
//            logger.info(" date 3 : ",date);
//            return null;
//        }
//    }
//}
