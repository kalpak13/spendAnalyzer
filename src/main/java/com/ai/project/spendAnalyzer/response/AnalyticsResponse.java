

package com.ai.project.spendAnalyzer.response;

import java.util.List;
import java.util.Map;

public class AnalyticsResponse {

    private String metric;
    private boolean isComparison;

    private List<Map<String, Object>> data;
    private List<Map<String, Object>> comparisonData;

    private String message;

    public AnalyticsResponse() {}

    public AnalyticsResponse(String metric,
                             boolean isComparison,
                             List<Map<String, Object>> data,
                             List<Map<String, Object>> comparisonData,
                             String message) {
        this.metric = metric;
        this.isComparison = isComparison;
        this.data = data;
        this.comparisonData = comparisonData;
        this.message = message;
    }

    public String getMetric() { return metric; }
    public void setMetric(String metric) { this.metric = metric; }

    public boolean isComparison() { return isComparison; }
    public void setComparison(boolean comparison) { isComparison = comparison; }

    public List<Map<String, Object>> getData() { return data; }
    public void setData(List<Map<String, Object>> data) { this.data = data; }

    public List<Map<String, Object>> getComparisonData() { return comparisonData; }
    public void setComparisonData(List<Map<String, Object>> comparisonData) {
        this.comparisonData = comparisonData;
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
//package com.ai.project.spendAnalyzer.response;
//
//public class AnalyticsResponse {
//    Object object;
//    String type;
//
//    public AnalyticsResponse(Object object, String type) {
//        this.object = object;
//        this.type = type;
//    }
//
//    public Object getObject() {
//        return object;
//    }
//
//    public void setObject(Object object) {
//        this.object = object;
//    }
//
//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//}
