package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Dto.TransactionRowDto;
import com.ai.project.spendAnalyzer.Entity.TransactionEntity;
import com.ai.project.spendAnalyzer.Repository.TransactionRepository;
import lombok.RequiredArgsConstructor;

import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class Loader {

    @Autowired
    ExcelReader excelReaderService;
    @Autowired
   TransactionMapperService mapperService;

    private final TransactionRepository transactionRepository;

   private static final Logger logger = LoggerFactory.getLogger(Loader.class);

    @Autowired
    VectorStore vectorStore;

    public Loader(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public void ingest(MultipartFile file) throws Exception {
        List<TransactionRowDto> rows = excelReaderService.read(file);
        List<Document> docs = new ArrayList<>();

        for (TransactionRowDto row : rows) {
            TransactionEntity entity = mapperService.map(row);

            TransactionEntity saved = transactionRepository.save(entity);


            Map<String, Object> metadata = getStringObjectMap(saved);

            docs.add(new Document(saved.getEmbeddingText(), metadata));
        }

        vectorStore.add(docs);

        logger.info("db insertion successful");

    }

    private static Map<String, Object> getStringObjectMap(TransactionEntity saved) {
        Map<String, Object> metadata = new HashMap<>();
        metadata.put("transactionId", saved.getId());
        metadata.put("txnDate", saved.getTxnDate() != null ? saved.getTxnDate().toString() : "");
        metadata.put("amount", saved.getAmount() != null ? saved.getAmount().toString() : "");
        metadata.put("merchantName", saved.getMerchantName());
        metadata.put("category", saved.getCategory());
        metadata.put("paymentMethod", saved.getPaymentMethod());
        metadata.put("transactionType", saved.getTransactionType());
        metadata.put("upiRefNo", saved.getUpiRefNo());
        return metadata;
    }
}


