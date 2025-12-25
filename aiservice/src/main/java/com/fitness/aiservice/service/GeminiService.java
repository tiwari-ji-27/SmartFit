//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        String response = webClient.post()
//                .uri(geminiApiUrl + geminiApiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//
//        return response;
//    }
//}



//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        try {
//            return webClient.post()
//                    .uri(geminiApiUrl + geminiApiKey)
//                    .header("Content-Type", "application/json")
//                    .bodyValue(requestBody)
//                    .retrieve()
//                    .bodyToMono(String.class)
//                    .block(); // Service currently uses blocking call in listener
//        } catch (WebClientResponseException.TooManyRequests e) {
//            return "ERROR_RATE_LIMIT";
//        } catch (Exception e) {
//            return "ERROR_GENERAL";
//        }
//    }
//}




//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import org.springframework.web.reactive.function.client.WebClientResponseException;
//import java.time.Duration;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        try {
//            return webClient.post()
//                    .uri(geminiApiUrl + geminiApiKey)
//                    .header("Content-Type", "application/json")
//                    .bodyValue(requestBody)
//                    .retrieve()
//                    .bodyToMono(String.class)
//                    .timeout(Duration.ofSeconds(10)) // Add timeout to prevent hanging
//                    .block();
//        } catch (WebClientResponseException.TooManyRequests e) {
//            return "ERROR_RATE_LIMIT";
//        } catch (Exception e) {
//            return "ERROR_GENERAL";
//        }
//    }
//}








//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import java.time.Duration;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        // Build the WebClient here to ensure it's ready for requests
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        // Constructing the exact payload Gemini expects
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        try {
//            return webClient.post()
//                    .uri(geminiApiUrl + geminiApiKey)
//                    .header("Content-Type", "application/json")
//                    .bodyValue(requestBody)
//                    .retrieve()
//                    .bodyToMono(String.class)
//                    .timeout(Duration.ofSeconds(15)) // Increased timeout for free tier
//                    .block();
//        } catch (Exception e) {
//            // Log the actual error to see if it's 401 (Auth) or 429 (Rate)
//            System.err.println("Gemini API Error: " + e.getMessage());
//            return "ERROR";
//        }
//    }
//}


//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        String response = webClient.post()
//                .uri(geminiApiUrl + geminiApiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//
//        return response;
//    }
//}

//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//import reactor.util.retry.Retry;
//import java.time.Duration;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        return webClient.post()
//                .uri(geminiApiUrl + geminiApiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                // Handle 429 specifically
//                .onStatus(status -> status.value() == 429, response ->
//                        Mono.error(new RuntimeException("Gemini Rate Limit Hit")))
//                .bodyToMono(String.class)
//                // Retry 3 times with a 5-second delay between each attempt
//                .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(5)))
//                .block();
//    }
//}

//package com.fitness.aiservice.service;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import reactor.core.publisher.Mono;
//import reactor.util.retry.Retry;
//import java.time.Duration;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        return webClient.post()
//                .uri(geminiApiUrl + geminiApiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .onStatus(status -> status.value() == 429, response ->
//                        Mono.error(new RuntimeException("Gemini Rate Limit Hit")))
//                .bodyToMono(String.class)
//                // Use Exponential Backoff: wait longer between each retry
//                .retryWhen(Retry.backoff(3, Duration.ofSeconds(10))
//                        .filter(throwable -> throwable.getMessage().contains("Rate Limit")))
//                .block();
//    }
//}



//package com.fitness.aiservice.service;
//
//import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
//import io.github.resilience4j.retry.annotation.Retry;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//import java.util.Map;
//
//@Service
//public class GeminiService {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.url}")
//    private String geminiApiUrl;
//
//    @Value("${gemini.api.key}")
//    private String geminiApiKey;
//
//    public GeminiService(WebClient.Builder webClientBuilder) {
//        this.webClient = webClientBuilder.build();
//    }
//
//    // This annotation ensures we never exceed 10 requests per minute
//    @RateLimiter(name = "geminiLimiter")
//    // This handles unexpected network blips
//    @Retry(name = "geminiRetry")
//    public String getAnswer(String question) {
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[] {
//                        Map.of("parts", new Object[]{
//                                Map.of("text", question)
//                        })
//                }
//        );
//
//        return webClient.post()
//                .uri(geminiApiUrl + geminiApiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//    }
//}


package com.fitness.aiservice.service;

import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import java.util.Map;

@Service
@Slf4j
public class GeminiService {

    private final WebClient webClient;

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    public GeminiService(WebClient.Builder webClientBuilder) {
        // Build the WebClient - ensuring it can handle larger AI responses
        this.webClient = webClientBuilder
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(2 * 1024 * 1024))
                .build();
    }

    /**
     * Sends a prompt to the Gemini API.
     * @RateLimiter: Ensures we stay within the Free Tier limits (configured in YML).
     * @Retry: Re-attempts the call if a 429 or 5xx error occurs.
     */
    @RateLimiter(name = "geminiLimiter")
    @Retry(name = "geminiRetry")
    public String getAnswer(String question) {
        log.info("Preparing request to Gemini API for prompt length: {}", question.length());

        // Construct the standard Google AI JSON body
        Map<String, Object> requestBody = Map.of(
                "contents", new Object[] {
                        Map.of("parts", new Object[]{
                                Map.of("text", question)
                        })
                }
        );

        try {
            // Logic: The URL must be: {base_url}{api_key}
            // Example YML value: https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key=
            return webClient.post()
                    .uri(geminiApiUrl + geminiApiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // Synchronous block for simplicity in a RabbitMQ consumer

        } catch (WebClientResponseException.TooManyRequests e) {
            log.error("CRITICAL: Gemini Free Tier Quota Exhausted (429). Check your AI Studio Console.");
            throw e; // Rethrow to let Resilience4j/RabbitMQ handle the delay
        } catch (Exception e) {
            log.error("Unexpected error calling Gemini API: {}", e.getMessage());
            throw new RuntimeException("AI Communication Failure", e);
        }
    }
}