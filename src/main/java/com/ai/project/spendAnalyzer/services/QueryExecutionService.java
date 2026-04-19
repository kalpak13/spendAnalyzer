
package com.ai.project.spendAnalyzer.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QueryExecutionService {

    private static final Logger logger = LoggerFactory.getLogger(QueryExecutionService.class);

    @PersistenceContext
    private EntityManager entityManager;

    public List<Map<String, Object>> execute(String sql) {

        logger.info("Executing SQL: {}", sql);

        List<?> rows = entityManager
                .createNativeQuery(sql)
                .getResultList();

        List<Map<String, Object>> result = new ArrayList<>();

        List<String> columnNames = getColumnNames(sql);

        for (Object row : rows) {

            Map<String, Object> map = new LinkedHashMap<>();

            // CASE 1: Single column (BigDecimal, String, etc.)
            if (!(row instanceof Object[])) {
                map.put(columnNames.get(0), row);
            }
            // CASE 2: Multiple columns
            else {
                Object[] arr = (Object[]) row;

                for (int i = 0; i < arr.length; i++) {
                    map.put(columnNames.get(i), arr[i]);
                }
            }

            result.add(map);
        }

        return result;
    }

    // ================= SIMPLE COLUMN PARSER =================

    private List<String> getColumnNames(String sql) {

        // VERY BASIC parsing → works for your current queries
        String selectPart = sql.toLowerCase()
                .split("from")[0]
                .replace("select", "")
                .trim();

        String[] parts = selectPart.split(",");

        List<String> columns = new ArrayList<>();

        for (String part : parts) {

            part = part.trim();

            if (part.contains(" as ")) {
                columns.add(part.split(" as ")[1].trim());
            } else {
                columns.add(part); // fallback
            }
        }

        return columns;
    }
}

