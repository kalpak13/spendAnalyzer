package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Dto.TransactionRowDto;
import org.springframework.ai.document.Document;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface Reader {

    List<TransactionRowDto> read(MultipartFile file);
List<Document> getData();
}
