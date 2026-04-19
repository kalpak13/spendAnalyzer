package com.ai.project.spendAnalyzer.Entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class QueryObject {

    private String queryType;
    private String metric;

    private Boolean isComparison;
    private String comparisonType;

    private List<String> category;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate compareStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate compareEndDate;

    private Integer topN;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private String transactionType;

    public QueryObject() {}

    // ================= HELPERS =================

    public boolean isComparison() {
        return Boolean.TRUE.equals(isComparison);
    }

    public String getTxnTypeSafe() {
        return transactionType != null ? transactionType : "DEBIT";
    }

    public List<String> getNormalizedCategories() {
        if (category == null) return List.of();
        return category.stream()
                .map(String::toLowerCase)
                .toList();
    }

    public void validate() {
        if (metric == null) {
            throw new IllegalArgumentException("Metric cannot be null");
        }

        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Date range missing");
        }

        if (isComparison() && (compareStartDate == null || compareEndDate == null)) {
            throw new IllegalArgumentException("Comparison dates missing");
        }
    }

    // ================= GETTERS / SETTERS =================

    public String getQueryType() { return queryType; }
    public void setQueryType(String queryType) { this.queryType = queryType; }

    public String getMetric() { return metric; }
    public void setMetric(String metric) { this.metric = metric; }

    public Boolean getIsComparison() { return isComparison; }
    public void setIsComparison(Boolean isComparison) { this.isComparison = isComparison; }

    public String getComparisonType() { return comparisonType; }
    public void setComparisonType(String comparisonType) { this.comparisonType = comparisonType; }

    public List<String> getCategory() { return category; }
    public void setCategory(List<String> category) { this.category = category; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public LocalDate getCompareStartDate() { return compareStartDate; }
    public void setCompareStartDate(LocalDate compareStartDate) { this.compareStartDate = compareStartDate; }

    public LocalDate getCompareEndDate() { return compareEndDate; }
    public void setCompareEndDate(LocalDate compareEndDate) { this.compareEndDate = compareEndDate; }

    public Integer getTopN() { return topN; }
    public void setTopN(Integer topN) { this.topN = topN; }

    public BigDecimal getMinAmount() { return minAmount; }
    public void setMinAmount(BigDecimal minAmount) { this.minAmount = minAmount; }

    public BigDecimal getMaxAmount() { return maxAmount; }
    public void setMaxAmount(BigDecimal maxAmount) { this.maxAmount = maxAmount; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
}


//package com.ai.project.spendAnalyzer.Entity;
//
//
//import java.math.BigDecimal;
//import java.time.LocalDate;
//import java.util.List;
//
//
//public class QueryObject {
//
//    private String queryType;
//    private String metric;
//    private Boolean isComparison;
//    private String comparisonType;
//    private List<String> category;
//    private LocalDate startDate;
//    private LocalDate endDate;
//    private LocalDate compareStartDate;
//    private LocalDate compareEndDate;
//    private Integer topN;
//    private BigDecimal minAmount;
//    private BigDecimal maxAmount;
//    private String transactionType;
//
//    public BigDecimal getMinAmount() {
//        return minAmount;
//    }
//
//    public void setMinAmount(BigDecimal minAmount) {
//        this.minAmount = minAmount;
//    }
//
//    public BigDecimal getMaxAmount() {
//        return maxAmount;
//    }
//
//    public void setMaxAmount(BigDecimal maxAmount) {
//        this.maxAmount = maxAmount;
//    }
//
//    public QueryObject() {
//    }
//
//    public QueryObject(String queryType, String metric, Boolean isComparison, LocalDate startDate, List<String> category, String comparisonType, LocalDate endDate, LocalDate compareStartDate, LocalDate compareEndDate, Integer topN, BigDecimal minAmount, BigDecimal maxAmount, String transactionType) {
//        this.queryType = queryType;
//        this.metric = metric;
//        this.isComparison = isComparison;
//        this.startDate = startDate;
//        this.category = category;
//        this.comparisonType = comparisonType;
//        this.endDate = endDate;
//        this.compareStartDate = compareStartDate;
//        this.compareEndDate = compareEndDate;
//        this.topN = topN;
//        this.minAmount = minAmount;
//        this.maxAmount = maxAmount;
//        this.transactionType = transactionType;
//    }
//
//    public Boolean getComparison() {
//        return isComparison;
//    }
//
//    public void setComparison(Boolean comparison) {
//        isComparison = comparison;
//    }
//
//    public String getComparisonType() {
//        return comparisonType;
//    }
//
//    public void setComparisonType(String comparisonType) {
//        this.comparisonType = comparisonType;
//    }
//
//    public LocalDate getCompareStartDate() {
//        return compareStartDate;
//    }
//
//    public void setCompareStartDate(LocalDate compareStartDate) {
//        this.compareStartDate = compareStartDate;
//    }
//
//    public LocalDate getCompareEndDate() {
//        return compareEndDate;
//    }
//
//    public void setCompareEndDate(LocalDate compareEndDate) {
//        this.compareEndDate = compareEndDate;
//    }
//
//    public String getQueryType() {
//        return queryType;
//    }
//
//    public void setQueryType(String queryType) {
//        this.queryType = queryType;
//    }
//
//    public String getMetric() {
//        return metric;
//    }
//
//    public void setMetric(String metric) {
//        this.metric = metric;
//    }
//
//    public List<String> getCategory() {
//        return category;
//    }
//
//    public void setCategory(List<String> category) {
//        this.category = category;
//    }
//
//    public LocalDate getStartDate() {
//        return startDate;
//    }
//
//    public void setStartDate(LocalDate startDate) {
//        this.startDate = startDate;
//    }
//
//    public LocalDate getEndDate() {
//        return endDate;
//    }
//
//    public void setEndDate(LocalDate endDate) {
//        this.endDate = endDate;
//    }
//
//    public Integer getTopN() {
//        return topN;
//    }
//
//    public void setTopN(Integer topN) {
//        this.topN = topN;
//    }
//
//    public String getTransactionType() {
//        return transactionType;
//    }
//
//    public void setTransactionType(String transactionType) {
//        this.transactionType = transactionType;
//    }
//}
