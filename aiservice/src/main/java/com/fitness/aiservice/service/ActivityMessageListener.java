//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityMessageListener {
//
//    private final ActivityAIService aiService;
//    private final RecommendationRepository recommendationRepository;
//
//    @RabbitListener(queues = "activity.queue")
//    public void processActivity(Activity activity) {
//        log.info("Received activity for processing: {}", activity.getId());
////        log.info("Generated Recommendation: {}", aiService.generateRecommendation(activity));
//        Recommendation recommendation = aiService.generateRecommendation(activity);
//        recommendationRepository.save(recommendation);
//    }
//}
//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityMessageListener {
//
//    private final ActivityAIService aiService;
//    private final RecommendationRepository recommendationRepository;
//
//    @RabbitListener(queues = "activity.queue")
//    public void processActivity(Activity activity) {
//        log.info("Received activity for processing: {}", activity.getId());
////        log.info("Generated Recommendation: {}", aiService.generateRecommendation(activity));
//        Recommendation recommendation = aiService.generateRecommendation(activity);
//        recommendationRepository.save(recommendation);
//    }
//}


//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityMessageListener {
//
//    private final ActivityAIService aiService;
//    private final RecommendationRepository recommendationRepository;
//
//    @RabbitListener(queues = "activity.queue")
//    public void processActivity(Activity activity) {
//        log.info("Received activity for processing: {}", activity.getId());
////        log.info("Generated Recommendation: {}", aiService.generateRecommendation(activity));
//        Recommendation recommendation = aiService.generateRecommendation(activity);
//        recommendationRepository.save(recommendation);
//    }
//}


//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityMessageListener {
//
//    private final ActivityAIService aiService;
//    private final RecommendationRepository recommendationRepository;
//
//    @RabbitListener(queues = "activity.queue")
//    public void processActivity(Activity activity) {
//        log.info("Received activity for processing: {}", activity.getId());
//
//        try {
//            // Respect Gemini Free Tier by waiting 5 seconds before calling the AI
//            Thread.sleep(5000);
//
//            Recommendation recommendation = aiService.generateRecommendation(activity);
//            recommendationRepository.save(recommendation);
//            log.info("Successfully generated and saved recommendation for: {}", activity.getId());
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//            log.error("Listener sleep interrupted", e);
//        } catch (Exception e) {
//            log.error("Error processing activity {}: {}", activity.getId(), e.getMessage());
//            // Re-throw if you want RabbitMQ's YML retry logic to kick in
//            throw e;
//        }
//    }
//}

//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.amqp.rabbit.annotation.RabbitListener;
//import org.springframework.stereotype.Service;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityMessageListener {
//
//    private final ActivityAIService aiService;
//    private final RecommendationRepository recommendationRepository;
//
//    @RabbitListener(queues = "activity.queue")
//    public void processActivity(Activity activity) {
//        log.info("Received activity for processing: {}", activity.getId());
//
//        try {
//            // Increased to 15 seconds to strictly follow Free Tier RPM (Requests Per Minute)
//            Thread.sleep(15000);
//
//            Recommendation recommendation = aiService.generateRecommendation(activity);
//            recommendationRepository.save(recommendation);
//            log.info("Successfully processed activity: {}", activity.getId());
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        } catch (Exception e) {
//            log.error("Error processing activity {}: {}", activity.getId(), e.getMessage());
//            // We throw the exception so RabbitMQ's YML retry logic handles it
//            throw new org.springframework.amqp.rabbit.support.ListenerExecutionFailedException("AI processing failed", e);
//        }
//    }
//}


package com.fitness.aiservice.service;

import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.support.ListenerExecutionFailedException;
import org.springframework.stereotype.Service;

/**
 * Listener to consume activity messages from RabbitMQ.
 * Integrates with AI service to generate fitness recommendations.
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {

    private final ActivityAIService aiService;
    private final RecommendationRepository recommendationRepository;

    /**
     * Consumes messages from the activity queue.
     * The rate of consumption is controlled by the 'prefetch' setting in YML
     * and the 'RateLimiter' in GeminiService.
     */
    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void processActivity(Activity activity) {
        log.info("Starting AI processing for Activity ID: {}", activity.getId());

        try {
            // This call will trigger the Resilience4j RateLimiter in GeminiService.
            // If the limit is reached, this thread will block until a slot is available.
            Recommendation recommendation = aiService.generateRecommendation(activity);

            // Save the result only if the AI successfully generated a response.
            recommendationRepository.save(recommendation);

            log.info("Successfully generated and saved recommendation for Activity: {}", activity.getId());

        } catch (Exception e) {
            log.error("Failed to process activity {}. Reason: {}", activity.getId(), e.getMessage());

            // Re-throwing the exception allows RabbitMQ to use the 'retry' logic
            // defined in your application.yml (initial-interval: 20000ms).
            throw new ListenerExecutionFailedException("AI service unavailable or rate limited", e);
        }
    }
}