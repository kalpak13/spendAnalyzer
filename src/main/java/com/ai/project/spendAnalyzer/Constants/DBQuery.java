package com.ai.project.spendAnalyzer.Constants;

public class DBQuery {

//    public static final String SUMMARY="SELECT \n" +
//            "            MONTH(txn_date) AS month,\n" +
//            "            SUM(CASE WHEN transaction_type = 'DEBIT' THEN amount_abs ELSE 0 END) AS debit,\n" +
//            "            SUM(CASE WHEN transaction_type = 'CREDIT' THEN amount_abs ELSE 0 END) AS credit\n" +
//            "        FROM transactions\n" +
//            "        GROUP BY MONTH(txn_date)\n" +
//            "        ORDER BY MONTH(txn_date)";

    public static final String TRANSACTION_TYPE_SUMMARY = "SELECT  \n" +
            "    MONTH(t.txn_date) AS month, \n" +
            "    SUM(CASE WHEN t.transaction_type = 'DEBIT' THEN t.amount_abs ELSE 0 END) AS debit, \n" +
            "    SUM(CASE WHEN t.transaction_type = 'CREDIT' THEN t.amount_abs ELSE 0 END) AS credit\n" +
            "FROM transactions t\n" +
            "JOIN (\n" +
            "    SELECT \n" +
            "        MIN(txn_date) AS min_date,\n" +
            "        MAX(txn_date) AS max_date\n" +
            "    FROM transactions\n" +
            ") bounds\n" +
            "WHERE t.txn_date >= GREATEST(bounds.min_date, :startDate)\n" +
            "  AND t.txn_date <= LEAST(bounds.max_date, :endDate)\n" +
            "GROUP BY MONTH(t.txn_date)\n" +
            "ORDER BY MONTH(t.txn_date)";


    public static final String CATEGORY_WISE_SUMMARY ="SELECT  \n" +
            "    MONTH(t.txn_date) AS month, \n" +
            "    SUM(CASE WHEN t.category = 'FOOD' THEN t.amount_abs ELSE 0 END) AS food, \n" +
            "    SUM(CASE WHEN t.category = 'GROCERIES' THEN t.amount_abs ELSE 0 END) AS groceries,\n" +
            "    SUM(CASE WHEN t.category = 'MEDICAL' THEN t.amount_abs ELSE 0 END) AS medical,\n" +
            "    SUM(CASE WHEN t.category = 'ENTERTAINMENT' THEN t.amount_abs ELSE 0 END) AS entertainment,\n" +
            "    SUM(CASE WHEN t.category = 'SHOPPING' THEN t.amount_abs ELSE 0 END) AS shopping,\n" +
            "    SUM(CASE WHEN t.category = 'FUEL' THEN t.amount_abs ELSE 0 END) AS fuel,\n" +
            "    SUM(CASE WHEN t.category = 'FINANCIAL' THEN t.amount_abs ELSE 0 END) AS financial,\n" +
            "    SUM(CASE WHEN t.category = 'PAYMENTS' THEN t.amount_abs ELSE 0 END) AS payments,\n" +
            "    SUM(CASE WHEN t.category = 'TRAVEL' THEN t.amount_abs ELSE 0 END) AS travel,\n" +
            "    SUM(CASE WHEN t.category = 'OTHER' THEN t.amount_abs ELSE 0 END) AS other\n" +
            "FROM transactions t\n" +
            "JOIN (\n" +
            "    SELECT \n" +
            "        MIN(txn_date) AS min_date,\n" +
            "        MAX(txn_date) AS max_date\n" +
            "    FROM transactions\n" +
            ") bounds\n" +
            "WHERE t.txn_date >= GREATEST(bounds.min_date, :startDate)\n" +
            "  AND t.txn_date <= LEAST(bounds.max_date, :endDate)\n" +
            "GROUP BY MONTH(t.txn_date)\n" +
            "ORDER BY MONTH(t.txn_date)";
}
