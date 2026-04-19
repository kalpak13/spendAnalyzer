package com.ai.project.spendAnalyzer.Dto;

public class TransactionRowDto {

    private String date;
    private String time;
    private String transactionDetails;
    private String otherTransactionDetails;
    private String yourAccount;
    private String amount;
    private String upiRefNo;
    private String orderId;
    private String remarks;
    private String tags;
    private String comment;

    public TransactionRowDto() {
    }

    public TransactionRowDto(String date, String time, String transactionDetails,
                             String otherTransactionDetails, String yourAccount,
                             String amount, String upiRefNo, String orderId,
                             String remarks, String tags, String comment) {
        this.date = date;
        this.time = time;
        this.transactionDetails = transactionDetails;
        this.otherTransactionDetails = otherTransactionDetails;
        this.yourAccount = yourAccount;
        this.amount = amount;
        this.upiRefNo = upiRefNo;
        this.orderId = orderId;
        this.remarks = remarks;
        this.tags = tags;
        this.comment = comment;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTransactionDetails() {
        return transactionDetails;
    }

    public void setTransactionDetails(String transactionDetails) {
        this.transactionDetails = transactionDetails;
    }

    public String getOtherTransactionDetails() {
        return otherTransactionDetails;
    }

    public void setOtherTransactionDetails(String otherTransactionDetails) {
        this.otherTransactionDetails = otherTransactionDetails;
    }

    public String getYourAccount() {
        return yourAccount;
    }

    public void setYourAccount(String yourAccount) {
        this.yourAccount = yourAccount;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getUpiRefNo() {
        return upiRefNo;
    }

    public void setUpiRefNo(String upiRefNo) {
        this.upiRefNo = upiRefNo;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public String getTags() {
        return tags;
    }

    public void setTags(String tags) {
        this.tags = tags;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }
}