package com.ai.project.spendAnalyzer;

import com.ai.project.spendAnalyzer.services.Loader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.ai.project.spendAnalyzer.repository")
@EntityScan(basePackages = "com.ai.project.spendAnalyzer.entity")
public class SpendAnalyzerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpendAnalyzerApplication.class, args);

	}



}
