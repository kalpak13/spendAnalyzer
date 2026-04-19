package com.ai.project.spendAnalyzer.Entity;


import java.math.BigDecimal;

public class SummaryEntity {
    String year;
    String month;
    BigDecimal  debit;
    BigDecimal credit;


    public BigDecimal getDebit() {
        return debit;
    }

    public void setDebit(BigDecimal debit) {
        this.debit = debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }

    public void setCredit(BigDecimal credit) {
        this.credit = credit;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public SummaryEntity(String year, BigDecimal credit, BigDecimal debit, String month) {
        this.year = year;
        this.credit = credit;
        this.debit = debit;
        this.month = month;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }
}
