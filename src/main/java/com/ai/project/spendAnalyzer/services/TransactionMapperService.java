package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Dto.TransactionRowDto;
import com.ai.project.spendAnalyzer.Entity.TransactionEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Service
public class  TransactionMapperService {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public TransactionEntity map(TransactionRowDto dto) {

        LocalDate date = parseDate(dto.getDate());
        LocalTime time = parseTime(dto.getTime());
        LocalDateTime dateTime = (date != null && time != null) ? LocalDateTime.of(date, time) : null;

        BigDecimal amount = parseAmount(dto.getAmount());
        BigDecimal amountAbs = amount != null ? amount.abs() : null;
        String transactionType = (amount != null && amount.signum() < 0) ? "DEBIT" : "CREDIT";

        String merchant = extractMerchant(dto.getTransactionDetails());
        String paymentMethod = extractPaymentMethod(dto.getOtherTransactionDetails(), dto.getTransactionDetails());
        String category = normalizeCategory(dto.getTags(), dto.getTransactionDetails());

        String rawRowText = buildRawRowText(dto);
        String embeddingText = buildEmbeddingText(date, time, amountAbs, transactionType, merchant, category, paymentMethod, dto);

        TransactionEntity entity = new TransactionEntity();
        entity.setTxnDate(date);
        entity.setTxnTime(time);
        entity.setTxnDateTime(dateTime);
        entity.setTransactionDetails(dto.getTransactionDetails());
        entity.setOtherTransactionDetails(dto.getOtherTransactionDetails());
        entity.setYourAccount(dto.getYourAccount());
        entity.setAmount(amount);
        entity.setAmountAbs(amountAbs);
        entity.setTransactionType(transactionType);
        entity.setUpiRefNo(dto.getUpiRefNo());
        entity.setOrderId(dto.getOrderId());
        entity.setRemarks(dto.getRemarks());
        entity.setTags(dto.getTags());
        entity.setComment(dto.getComment());
        entity.setMerchantName(merchant);
        entity.setPaymentMethod(paymentMethod);
        entity.setCategory(category);
        entity.setRawRowText(rawRowText);
        entity.setEmbeddingText(embeddingText);

        return entity;
    }

    private LocalDate parseDate(String date) {
        try {
            return (date == null || date.isBlank()) ? null : LocalDate.parse(date.trim(), DATE_FORMAT);
        } catch (Exception e) {
            return null;
        }
    }

    private LocalTime parseTime(String time) {
        try {
            return (time == null || time.isBlank()) ? null : LocalTime.parse(time.trim(), TIME_FORMAT);
        } catch (Exception e) {
            return null;
        }
    }

    private BigDecimal parseAmount(String amount) {
        try {
            if (amount == null || amount.isBlank()) return null;
            String cleaned = amount.replace(",", "").trim();
            return new BigDecimal(cleaned);
        } catch (Exception e) {
            return null;
        }
    }

    private String extractMerchant(String transactionDetails) {
        if (transactionDetails == null) return "";
        return transactionDetails
                .replace("Paid to", "")
                .replace("Received from", "")
                .replace("Sent to", "")
                .trim();
    }

    private String extractPaymentMethod(String other, String transactionDetails) {
        String text = ((other == null ? "" : other) + " " + (transactionDetails == null ? "" : transactionDetails)).toLowerCase();

        if (text.contains("upi") || text.contains("@")) return "UPI";
        if (text.contains("card")) return "CARD";
        if (text.contains("bank")) return "BANK";
        if (text.contains("wallet") || text.contains("paytm") || text.contains("phonepe") || text.contains("gpay")) return "WALLET";

        return "UNKNOWN";
    }

    private String normalizeCategory(String tags, String details) {
        String text = ((tags == null ? "" : tags) + " " + (details == null ? "" : details)).toLowerCase();

        if (text.contains("food") || text.contains("zomato") || text.contains("swiggy") || text.contains("dairy") || text.contains("sweet")) return "FOOD";
        if (text.contains("grocer") || text.contains("blinkit") || text.contains("instamart")) return "GROCERIES";
        if (text.contains("medical") || text.contains("medico") || text.contains("pharmacy")) return "MEDICAL";
        if (text.contains("entertainment")) return "ENTERTAINMENT";
        if(text.contains("shopping")) return "SHOPPING";
        if(text.contains("fuel")) return "FUEL";
        if(text.contains("travel") || text.contains("taxi")) return "TRAVEL";
        if(text.contains("insurance") || text.contains("self transfer") || text.contains("financial") || text.contains("money received")) return "FINANCIAL";
        if(text.contains("bill payments") || text.contains("transfers") || text.contains("services") || text.contains("money transfer") ||
        text.contains("automatic payment") || text.contains("rent") ||text.contains("gym")) return "PAYMENTS";

        return "OTHER";
    }

    private String buildRawRowText(TransactionRowDto dto) {
        return String.join(" | ",
                "Date: " + safe(dto.getDate()),
                "Time: " + safe(dto.getTime()),
                "Transaction Details: " + safe(dto.getTransactionDetails()),
                "Other Transaction Details: " + safe(dto.getOtherTransactionDetails()),
                "Your Account: " + safe(dto.getYourAccount()),
                "Amount: " + safe(dto.getAmount()),
                "UPI Ref No: " + safe(dto.getUpiRefNo()),
                "Order ID: " + safe(dto.getOrderId()),
                "Remarks: " + safe(dto.getRemarks()),
                "Tags: " + safe(dto.getTags()),
                "Comment: " + safe(dto.getComment())
        );
    }

    private String buildEmbeddingText(LocalDate date,
                                      LocalTime time,
                                      BigDecimal amountAbs,
                                      String transactionType,
                                      String merchant,
                                      String category,
                                      String paymentMethod,
                                      TransactionRowDto dto) {

        return """
                Transaction on %s at %s.
                %s of %s INR with %s.
                Category: %s.
                Payment method: %s.
                UPI reference: %s.
                Account: %s.
                Remarks: %s.
                Raw details: %s, %s.
                """.formatted(
                safe(date),
                safe(time),
                safe(transactionType),
                safe(amountAbs),
                safe(merchant),
                safe(category),
                safe(paymentMethod),
                safe(dto.getUpiRefNo()),
                safe(dto.getYourAccount()),
                safe(dto.getRemarks()),
                safe(dto.getTransactionDetails()),
                safe(dto.getOtherTransactionDetails())
        );
    }

    private String safe(Object obj) {
        return obj == null ? "" : obj.toString();
    }
}
