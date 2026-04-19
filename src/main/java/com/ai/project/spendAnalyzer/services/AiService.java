package com.ai.project.spendAnalyzer.services;

import com.ai.project.spendAnalyzer.AiPrompts.AiPrompts;
import com.ai.project.spendAnalyzer.Entity.QueryObject;
import com.ai.project.spendAnalyzer.response.AnalyticsResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class AiService {

    private static final Logger logger = LoggerFactory.getLogger(AiService.class);

    private final ChatClient chatClient;


    public AiService(ChatClient client) {
        this.chatClient = client;
    }

    public String generateExplanation(String userQuery, AnalyticsResponse data) {
        String response;
        try {

            if (data == null || data.getData() == null || data.getData().isEmpty()) {
                return "No transactions found for the given period.";
            }
            ObjectMapper mapper = new ObjectMapper();
            String json = mapper.writeValueAsString(data);
            String prompt = getPromptByMetric(data);

            response = chatClient.prompt()
                    .advisors(new SimpleLoggerAdvisor())
                    .system(sp -> sp.text(prompt).param("today", LocalDate.now()).param("userQuery", userQuery).param("data", json))
                    .call()
                    .content();

            logger.info("LLM Response: {}", response);

        } catch (Exception e) {
            logger.error("JSON parsing failed", e);
            return "Unable to generate explanation at the moment.";
        }

        return response;
    }


    private String getPromptByMetric(AnalyticsResponse intent) {

        if (intent == null || intent.getMetric() == null) {
            return AiPrompts.DEFAULT_PROMPT;
        }

        return switch (intent.getMetric()) {

            case "TREND" -> AiPrompts.TREND_PROMPT;

            case "ANOMALY" -> AiPrompts.ANOMALY_PROMPT;

            case "SUMMARY", "SAVINGS_ADVICE" -> AiPrompts.SUMMARY_PROMPT;

            default -> AiPrompts.DEFAULT_PROMPT;
        };
    }
}