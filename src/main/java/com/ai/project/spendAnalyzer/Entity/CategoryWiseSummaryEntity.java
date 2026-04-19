package com.ai.project.spendAnalyzer.Entity;

import java.math.BigDecimal;

public class CategoryWiseSummaryEntity {
    String year;
    String month;
    BigDecimal food;
    BigDecimal groceries;
    BigDecimal medical;
    BigDecimal entertainment;
    BigDecimal shopping;
    BigDecimal fuel;
    BigDecimal financial;
    BigDecimal payments;
    BigDecimal travel;
    BigDecimal other;

    public CategoryWiseSummaryEntity() {
    }

    public CategoryWiseSummaryEntity(String year,String month, BigDecimal food, BigDecimal groceries, BigDecimal medical, BigDecimal entertainment, BigDecimal shopping, BigDecimal fuel, BigDecimal financial, BigDecimal payments, BigDecimal travel, BigDecimal other) {
        this.month = month;
        this.year=year;
        this.food = food;
        this.groceries = groceries;
        this.medical = medical;
        this.entertainment = entertainment;
        this.shopping = shopping;
        this.fuel = fuel;
        this.financial = financial;
        this.payments = payments;
        this.travel = travel;
        this.other = other;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public BigDecimal getFood() {
        return food;
    }

    public void setFood(BigDecimal food) {
        this.food = food;
    }

    public BigDecimal getGroceries() {
        return groceries;
    }

    public void setGroceries(BigDecimal groceries) {
        this.groceries = groceries;
    }

    public BigDecimal getMedical() {
        return medical;
    }

    public void setMedical(BigDecimal medical) {
        this.medical = medical;
    }

    public BigDecimal getEntertainment() {
        return entertainment;
    }

    public void setEntertainment(BigDecimal entertainment) {
        this.entertainment = entertainment;
    }

    public BigDecimal getShopping() {
        return shopping;
    }

    public void setShopping(BigDecimal shopping) {
        this.shopping = shopping;
    }

    public BigDecimal getFuel() {
        return fuel;
    }

    public void setFuel(BigDecimal fuel) {
        this.fuel = fuel;
    }

    public BigDecimal getFinancial() {
        return financial;
    }

    public void setFinancial(BigDecimal financial) {
        this.financial = financial;
    }

    public BigDecimal getPayments() {
        return payments;
    }

    public void setPayments(BigDecimal payments) {
        this.payments = payments;
    }

    public BigDecimal getTravel() {
        return travel;
    }

    public void setTravel(BigDecimal travel) {
        this.travel = travel;
    }

    public BigDecimal getOther() {
        return other;
    }

    public void setOther(BigDecimal other) {
        this.other = other;
    }
}
