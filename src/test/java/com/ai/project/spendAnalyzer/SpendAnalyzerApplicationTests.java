package com.ai.project.spendAnalyzer;

import com.ai.project.spendAnalyzer.Dto.TransactionRowDto;
import com.ai.project.spendAnalyzer.Entity.TransactionEntity;
import com.ai.project.spendAnalyzer.Repository.TransactionRepository;
import com.ai.project.spendAnalyzer.services.ExcelReader;
import com.ai.project.spendAnalyzer.services.Loader;
import com.ai.project.spendAnalyzer.services.TransactionMapperService;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



@SpringBootTest

class SpendAnalyzerApplicationTests {

	@Autowired
	Loader loader;

	private static final Logger log = LoggerFactory.getLogger(SpendAnalyzerApplicationTests.class);
	@Test
	void contextLoads() {
	}
 @Test
 void loadData(){
	 log.info("inserting data in mariadb");
	 String filePath = "src/main/resources/static/paytmStatments.xlsx";
//	 try {
//		 loader.ingest(filePath);
//	 }catch (Exception e){
//		 e.printStackTrace();
//	 }


 }


}
