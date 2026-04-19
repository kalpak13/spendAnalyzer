
package com.ai.project.spendAnalyzer.Entity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "transactions")
public class TransactionEntity  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "txn_date")
    private LocalDate txnDate;
    @Column(name = "txn_time")
    private LocalTime txnTime;
    @Column(name = "txn_datetime")
    private LocalDateTime txnDateTime;

    @Column(name = "transaction_details",length = 500)
    private String transactionDetails;

    @Column(name = "other_transaction_details",length = 500)
    private String otherTransactionDetails;

    @Column(name = "your_account")
    private String yourAccount;

    @Column(name = "amount",precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "amount_abs",precision = 12, scale = 2)
    private BigDecimal amountAbs;

    @Column(name = "transaction_type")
    private String transactionType;

    @Column(name = "upi_ref_no")
    private String upiRefNo;

    @Column(name = "order_id")
    private String orderId;

    @Column(name = "remarks")
    private String remarks;

    @Column(name = "tags")
    private String tags;

    @Column(name = "comment",length=100)
    private String comment;

    @Column(name = "merchant_name")
    private String merchantName;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Column(name = "category")
    private String category;

    @Lob
    @Column(name = "raw_row_text",length = 500)
    private String rawRowText;

    @Lob
    @Column(name = "embedding_text",length=600)
    private String embeddingText;

    // ===== Getters and Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }



    public LocalDate getTxnDate() {
        return txnDate;
    }

    public void setTxnDate(LocalDate txnDate) {
        this.txnDate = txnDate;
    }

    public LocalTime getTxnTime() {
        return txnTime;
    }

    public void setTxnTime(LocalTime txnTime) {
        this.txnTime = txnTime;
    }

    public LocalDateTime getTxnDateTime() {
        return txnDateTime;
    }

    public void setTxnDateTime(LocalDateTime txnDateTime) {
        this.txnDateTime = txnDateTime;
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

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getAmountAbs() {
        return amountAbs;
    }

    public void setAmountAbs(BigDecimal amountAbs) {
        this.amountAbs = amountAbs;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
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

    public String getMerchantName() {
        return merchantName;
    }

    public void setMerchantName(String merchantName) {
        this.merchantName = merchantName;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getRawRowText() {
        return rawRowText;
    }

    public void setRawRowText(String rawRowText) {
        this.rawRowText = rawRowText;
    }

    public String getEmbeddingText() {
        return embeddingText;
    }

    public void setEmbeddingText(String embeddingText) {
        this.embeddingText = embeddingText;
    }
}

