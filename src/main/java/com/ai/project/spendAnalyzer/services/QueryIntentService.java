package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.Entity.QueryObject;
import com.ai.project.spendAnalyzer.response.AnalyticsResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class QueryIntentService {

    private final ChatClient chatClient;
    private final AnalyticsService analyticsService;
    private final AiService aiService;

    private static final Logger logger = LoggerFactory.getLogger(QueryIntentService.class);

    public QueryIntentService(ChatClient client,
                              AnalyticsService analyticsService,
                              AiService aiService) {
        this.chatClient = client;
        this.analyticsService = analyticsService;
        this.aiService = aiService;
    }

    // ================= INTENT EXTRACTION =================

    public QueryObject extractIntent(String userQuery) {

        String response = chatClient.prompt()
                .advisors(new SimpleLoggerAdvisor())
                .user("""
                        Today's date is %s.
                        
                        Extract intent in STRICT JSON format only.
                        Do NOT add explanation.
                        
                        User Query:
                        %s
                        """.formatted(LocalDate.now(), userQuery))
                .call()
                .content();

        logger.info("LLM Response: {}", response);

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.findAndRegisterModules(); // for LocalDate

            QueryObject obj = mapper.readValue(response, QueryObject.class);

            obj.validate();

            return obj;

        } catch (Exception e) {
            logger.error("JSON parsing failed", e);
            throw new RuntimeException("Invalid AI response: " + response);
        }
    }

    // ================= MAIN ENTRY =================

    public String handleUserQuery(String userQuery) {

        // Step 1: Extract intent
        QueryObject intent = extractIntent(userQuery);

        logger.info("Parsed Intent: metric={}, type={}, comparison={}",
                intent.getMetric(),
                intent.getQueryType(),
                intent.isComparison()
        );

        // Step 2: Execute analytics
        AnalyticsResponse response = analyticsService.process(intent);

        return aiService.generateExplanation(userQuery, response);


    }
}