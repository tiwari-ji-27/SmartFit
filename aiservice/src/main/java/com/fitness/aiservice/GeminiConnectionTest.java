package com.fitness.aiservice;

import com.fitness.aiservice.service.GeminiService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class GeminiConnectionTest implements CommandLineRunner {

    private final GeminiService geminiService;

    public GeminiConnectionTest(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @Override
    public void run(String... args) {
        log.info("--- STARTING DIRECT GEMINI CONNECTION TEST ---");
        try {
            String testPrompt = "Hello Gemini, return the word 'SUCCESS' if you can read this.";
            String response = geminiService.getAnswer(testPrompt);
            log.info("--- GEMINI TEST RESPONSE: {} ---", response);
        } catch (Exception e) {
            log.error("--- GEMINI TEST FAILED ---");
            log.error("Error Detail: {}", e.getMessage());
            log.info("Check your API Key and URL in application.yml");
        }
    }
}