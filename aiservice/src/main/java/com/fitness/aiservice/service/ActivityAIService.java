//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.List;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//    private final GeminiService geminiService;
//
//    public Recommendation generateRecommendation(Activity activity) {
//        String prompt = createPromptForActivity(activity);
//        String aiResponse = geminiService.getAnswer(prompt);
//        log.info("RESPONSE FROM AI: {} ", aiResponse);
//        return processAiResponse(activity, aiResponse);
//    }
//
//    private Recommendation processAiResponse(Activity activity, String aiResponse) {
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            JsonNode rootNode = mapper.readTree(aiResponse);
//
//            JsonNode textNode = rootNode.path("candidates")
//                    .get(0)
//                    .path("content")
//                    .path("parts")
//                    .get(0)
//                    .path("text");
//
//            String jsonContent = textNode.asText()
//                    .replaceAll("```json\\n","")
//                    .replaceAll("\\n```", "")
//                    .trim();
//
////            log.info("PARSED RESPONSE FROM AI: {} ", jsonContent);
//
//            JsonNode analysisJson = mapper.readTree(jsonContent);
//            JsonNode analysisNode = analysisJson.path("analysis");
//
//            StringBuilder fullAnalysis = new StringBuilder();
//            addAnalysisSection(fullAnalysis, analysisNode, "overall", "Overall:");
//            addAnalysisSection(fullAnalysis, analysisNode, "pace", "Pace:");
//            addAnalysisSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate:");
//            addAnalysisSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories:");
//
//            List<String> improvements = extractImprovements(analysisJson.path("improvements"));
//            List<String> suggestions = extractSuggestions(analysisJson.path("suggestions"));
//            List<String> safety = extractSafetyGuidelines(analysisJson.path("safety"));
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(fullAnalysis.toString().trim())
//                    .improvements(improvements)
//                    .suggestions(suggestions)
//                    .safety(safety)
//                    .createdAt(LocalDateTime.now())
//                    .build();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return createDefaultRecommendation(activity);
//        }
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId())
//                .userId(activity.getUserId())
//                .activityType(activity.getType())
//                .recommendation("Unable to generate detailed analysis")
//                .improvements(Collections.singletonList("Continue with your current routine"))
//                .suggestions(Collections.singletonList("Consider consulting a fitness professional"))
//                .safety(Arrays.asList(
//                        "Always warm up before exercise",
//                        "Stay hydrated",
//                        "Listen to your body"
//                ))
//                .createdAt(LocalDateTime.now())
//                .build();
//    }
//
//    private List<String> extractSafetyGuidelines(JsonNode safetyNode) {
//        List<String> safety = new ArrayList<>();
//        if (safetyNode.isArray()) {
//            safetyNode.forEach(item -> safety.add(item.asText()));
//        }
//        return safety.isEmpty() ?
//                Collections.singletonList("Follow general safety guidelines") :
//                safety;
//    }
//
//    private List<String> extractSuggestions(JsonNode suggestionsNode) {
//        List<String> suggestions = new ArrayList<>();
//        if (suggestionsNode.isArray()) {
//            suggestionsNode.forEach(suggestion -> {
//                String workout = suggestion.path("workout").asText();
//                String description = suggestion.path("description").asText();
//                suggestions.add(String.format("%s: %s", workout, description));
//            });
//        }
//        return suggestions.isEmpty() ?
//                Collections.singletonList("No specific suggestions provided") :
//                suggestions;
//    }
//
//    private List<String> extractImprovements(JsonNode improvementsNode) {
//        List<String> improvements = new ArrayList<>();
//        if (improvementsNode.isArray()) {
//            improvementsNode.forEach(improvement -> {
//                String area = improvement.path("area").asText();
//                String detail = improvement.path("recommendation").asText();
//                improvements.add(String.format("%s: %s", area, detail));
//            });
//        }
//        return improvements.isEmpty() ?
//                Collections.singletonList("No specific improvements provided") :
//                improvements;
//    }
//
//    private void addAnalysisSection(StringBuilder fullAnalysis, JsonNode analysisNode, String key, String prefix) {
//        if (!analysisNode.path(key).isMissingNode()) {
//            fullAnalysis.append(prefix)
//                    .append(analysisNode.path(key).asText())
//                    .append("\n\n");
//        }
//    }
//
//    private String createPromptForActivity(Activity activity) {
//        return String.format("""
//        Analyze this fitness activity and provide detailed recommendations in the following EXACT JSON format:
//        {
//          "analysis": {
//            "overall": "Overall analysis here",
//            "pace": "Pace analysis here",
//            "heartRate": "Heart rate analysis here",
//            "caloriesBurned": "Calories analysis here"
//          },
//          "improvements": [
//            {
//              "area": "Area name",
//              "recommendation": "Detailed recommendation"
//            }
//          ],
//          "suggestions": [
//            {
//              "workout": "Workout name",
//              "description": "Detailed workout description"
//            }
//          ],
//          "safety": [
//            "Safety point 1",
//            "Safety point 2"
//          ]
//        }
//
//        Analyze this activity:
//        Activity Type: %s
//        Duration: %d minutes
//        Calories Burned: %d
//       Additional Metrics: %s
//
//        Provide detailed analysis focusing on performance, improvements, next workout suggestions, and safety guidelines.
//        Ensure the response follows the EXACT JSON format shown above.
//        """,
//                activity.getType(),
//                activity.getDuration(),
//                activity.getCaloriesBurned(),
//                activity.getAdditionalMetrics()
//        );
//    }
//}

//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import java.time.LocalDateTime;
//import java.util.*;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//    private final GeminiService geminiService;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public Recommendation generateRecommendation(Activity activity) {
//        String prompt = createPromptForActivity(activity);
//        String aiResponse = geminiService.getAnswer(prompt);
//
//        if ("ERROR_RATE_LIMIT".equals(aiResponse) || "ERROR_GENERAL".equals(aiResponse)) {
//            log.warn("AI Service unavailable (Rate Limit/Error). Creating default recommendation for activity: {}", activity.getId());
//            return createDefaultRecommendation(activity);
//        }
//
//        return processAiResponse(activity, aiResponse);
//    }
//
//    private Recommendation processAiResponse(Activity activity, String aiResponse) {
//        try {
//            JsonNode rootNode = mapper.readTree(aiResponse);
//            String jsonContent = rootNode.path("candidates").get(0).path("content")
//                    .path("parts").get(0).path("text").asText()
//                    .replaceAll("```json\\n", "").replaceAll("\\n```", "").trim();
//
//            JsonNode analysisJson = mapper.readTree(jsonContent);
//            JsonNode analysisNode = analysisJson.path("analysis");
//
//            StringBuilder fullAnalysis = new StringBuilder();
//            addSection(fullAnalysis, analysisNode, "overall", "Overall: ");
//            addSection(fullAnalysis, analysisNode, "pace", "Pace: ");
//            addSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate: ");
//            addSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories: ");
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(fullAnalysis.toString().trim())
//                    .improvements(extractList(analysisJson.path("improvements"), "area", "recommendation"))
//                    .suggestions(extractList(analysisJson.path("suggestions"), "workout", "description"))
//                    .safety(extractSafety(analysisJson.path("safety")))
//                    .createdAt(LocalDateTime.now())
//                    .build();
//        } catch (Exception e) {
//            log.error("Parsing failed: {}", e.getMessage());
//            return createDefaultRecommendation(activity);
//        }
//    }
//
//    private void addSection(StringBuilder sb, JsonNode node, String key, String prefix) {
//        if (!node.path(key).isMissingNode()) {
//            sb.append(prefix).append(node.path(key).asText()).append("\n\n");
//        }
//    }
//
//    private List<String> extractList(JsonNode node, String key1, String key2) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(i -> list.add(i.path(key1).asText() + ": " + i.path(key2).asText()));
//        }
//        return list.isEmpty() ? Collections.singletonList("No specific data provided") : list;
//    }
//
//    private List<String> extractSafety(JsonNode node) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) node.forEach(i -> list.add(i.asText()));
//        return list.isEmpty() ? Collections.singletonList("Follow general safety guidelines") : list;
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId()).userId(activity.getUserId()).activityType(activity.getType())
//                .recommendation("Analysis temporarily unavailable due to high traffic.")
//                .improvements(Collections.singletonList("Maintain current consistency."))
//                .suggestions(Collections.singletonList("Rest and recover until the system resets."))
//                .safety(Arrays.asList("Warm up properly", "Stay hydrated"))
//                .createdAt(LocalDateTime.now()).build();
//    }
//
//    private String createPromptForActivity(Activity activity) {
//        return String.format("Analyze this fitness activity and provide detailed recommendations in EXACT JSON format. " +
//                        "Activity Type: %s, Duration: %d min, Calories: %d. Provide 'analysis' object with overall/pace/heartRate/caloriesBurned, " +
//                        "and 'improvements', 'suggestions', 'safety' arrays.",
//                activity.getType(), activity.getDuration(), activity.getCaloriesBurned());
//    }
//}

//





//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.List;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//
//    private final GeminiService geminiService;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public Recommendation generateRecommendation(Activity activity) {
//        try {
//            // Rate Limiting: Add a 4-second delay to stay within Gemini free tier limits (approx 15 RPM)
//            Thread.sleep(4000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        String prompt = createPromptForActivity(activity);
//        String aiResponse = geminiService.getAnswer(prompt);
//
//        // Check for error flags from GeminiService
//        if ("ERROR_RATE_LIMIT".equals(aiResponse) || "ERROR_GENERAL".equals(aiResponse)) {
//            log.warn("AI Service unavailable or rate limited for activity: {}", activity.getId());
//            return createDefaultRecommendation(activity);
//        }
//
//        return processAiResponse(activity, aiResponse);
//    }
//
//    private Recommendation processAiResponse(Activity activity, String aiResponse) {
//        try {
//            JsonNode rootNode = mapper.readTree(aiResponse);
//
//            // Navigate Gemini's response structure to find the generated text
//            String rawText = rootNode.path("candidates").get(0)
//                    .path("content").path("parts").get(0)
//                    .path("text").asText();
//
//            // Clean Markdown code blocks (e.g., ```json ... ```) if the AI includes them
//            String jsonContent = rawText.replaceAll("```json", "")
//                    .replaceAll("```", "")
//                    .trim();
//
//            JsonNode analysisJson = mapper.readTree(jsonContent);
//            JsonNode analysisNode = analysisJson.path("analysis");
//
//            // Format the analysis sections into a readable string
//            StringBuilder fullAnalysis = new StringBuilder();
//            addSection(fullAnalysis, analysisNode, "overall", "Overall: ");
//            addSection(fullAnalysis, analysisNode, "pace", "Pace: ");
//            addSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate: ");
//            addSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories: ");
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(fullAnalysis.toString().trim())
//                    .improvements(extractList(analysisJson.path("improvements"), "area", "recommendation"))
//                    .suggestions(extractList(analysisJson.path("suggestions"), "workout", "description"))
//                    .safety(extractSafety(analysisJson.path("safety")))
//                    .createdAt(LocalDateTime.now())
//                    .build();
//
//        } catch (Exception e) {
//            log.error("Failed to parse AI response for activity {}: {}. Raw response: {}",
//                    activity.getId(), e.getMessage(), aiResponse);
//            return createDefaultRecommendation(activity);
//        }
//    }
//
//    private void addSection(StringBuilder sb, JsonNode node, String key, String prefix) {
//        if (!node.path(key).isMissingNode()) {
//            sb.append(prefix).append(node.path(key).asText()).append("\n\n");
//        }
//    }
//
//    private List<String> extractList(JsonNode node, String key1, String key2) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> {
//                String val1 = item.path(key1).asText();
//                String val2 = item.path(key2).asText();
//                if (!val1.isEmpty() && !val2.isEmpty()) {
//                    list.add(val1 + ": " + val2);
//                }
//            });
//        }
//        return list.isEmpty() ? Collections.singletonList("No specific details provided") : list;
//    }
//
//    private List<String> extractSafety(JsonNode node) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> list.add(item.asText()));
//        }
//        return list.isEmpty() ? Collections.singletonList("Follow standard safety protocols.") : list;
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId())
//                .userId(activity.getUserId())
//                .activityType(activity.getType())
//                .recommendation("Analysis is currently unavailable due to high API traffic.")
//                .improvements(Collections.singletonList("Continue with your current consistency."))
//                .suggestions(Collections.singletonList("Focus on proper hydration and rest."))
//                .safety(Arrays.asList("Warm up properly", "Stay hydrated", "Listen to your body"))
//                .createdAt(LocalDateTime.now())
//                .build();
//    }
//
//    private String createPromptForActivity(Activity activity) {
//        return String.format(
//                "Return ONLY a raw JSON object. Do not include markdown or explanations. " +
//                        "Analyze this activity: Type: %s, Duration: %d min, Calories: %d. " +
//                        "JSON structure: {\"analysis\":{\"overall\":\"...\",\"pace\":\"...\",\"heartRate\":\"...\",\"caloriesBurned\":\"...\"}, " +
//                        "\"improvements\":[{\"area\":\"...\",\"recommendation\":\"...\"}], " +
//                        "\"suggestions\":[{\"workout\":\"...\",\"description\":\"...\"}], " +
//                        "\"safety\":[\"...\"]}",
//                activity.getType(), activity.getDuration(), activity.getCaloriesBurned()
//        );
//    }
//}



//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.List;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//
//    private final GeminiService geminiService;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public Recommendation generateRecommendation(Activity activity) {
//        try {
//            // Mandatory delay to stay within Gemini free tier limits (approx 15 RPM)
//            log.info("Waiting 10s before calling Gemini API for activity: {}", activity.getId());
//            Thread.sleep(10000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        String prompt = createPromptForActivity(activity);
//        String aiResponse = geminiService.getAnswer(prompt);
//
//        if ("ERROR_RATE_LIMIT".equals(aiResponse)) {
//            log.error("STILL RATE LIMITED. Your API key needs more time to reset.");
//            return createDefaultRecommendation(activity);
//        } else if ("ERROR_GENERAL".equals(aiResponse)) {
//            log.error("GENERAL API ERROR. Check if your API Key is valid and active.");
//            return createDefaultRecommendation(activity);
//        }
//
//        return processAiResponse(activity, aiResponse);
//    }
//
//    private Recommendation processAiResponse(Activity activity, String aiResponse) {
//        try {
//            JsonNode rootNode = mapper.readTree(aiResponse);
//
//            String rawText = rootNode.path("candidates").get(0)
//                    .path("content").path("parts").get(0)
//                    .path("text").asText();
//
//            // Clean Markdown code blocks if the AI includes them
//            String jsonContent = rawText.replaceAll("```json", "")
//                    .replaceAll("```", "")
//                    .trim();
//
//            JsonNode analysisJson = mapper.readTree(jsonContent);
//            JsonNode analysisNode = analysisJson.path("analysis");
//
//            StringBuilder fullAnalysis = new StringBuilder();
//            addSection(fullAnalysis, analysisNode, "overall", "Overall: ");
//            addSection(fullAnalysis, analysisNode, "pace", "Pace: ");
//            addSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate: ");
//            addSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories: ");
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(fullAnalysis.toString().trim())
//                    .improvements(extractList(analysisJson.path("improvements"), "area", "recommendation"))
//                    .suggestions(extractList(analysisJson.path("suggestions"), "workout", "description"))
//                    .safety(extractSafety(analysisJson.path("safety")))
//                    .createdAt(LocalDateTime.now())
//                    .build();
//
//        } catch (Exception e) {
//            log.error("Failed to parse AI response for activity {}: {}. Raw response: {}",
//                    activity.getId(), e.getMessage(), aiResponse);
//            return createDefaultRecommendation(activity);
//        }
//    }
//
//    private void addSection(StringBuilder sb, JsonNode node, String key, String prefix) {
//        if (!node.path(key).isMissingNode()) {
//            sb.append(prefix).append(node.path(key).asText()).append("\n\n");
//        }
//    }
//
//    private List<String> extractList(JsonNode node, String key1, String key2) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> {
//                String val1 = item.path(key1).asText();
//                String val2 = item.path(key2).asText();
//                if (!val1.isEmpty() && !val2.isEmpty()) {
//                    list.add(val1 + ": " + val2);
//                }
//            });
//        }
//        return list.isEmpty() ? Collections.singletonList("No specific details provided") : list;
//    }
//
//    private List<String> extractSafety(JsonNode node) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> list.add(item.asText()));
//        }
//        return list.isEmpty() ? Collections.singletonList("Follow standard safety protocols.") : list;
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId())
//                .userId(activity.getUserId())
//                .activityType(activity.getType())
//                .recommendation("Analysis pending. The AI system is currently rate-limited. Please refresh in a few moments.")
//                .improvements(Collections.singletonList("Syncing data..."))
//                .suggestions(Collections.singletonList("Please wait for the AI quota to reset."))
//                .safety(Arrays.asList("Stay hydrated", "Listen to your body"))
//                .createdAt(LocalDateTime.now())
//                .build();
//    }
//
//    private String createPromptForActivity(Activity activity) {
//        return String.format(
//                "Return ONLY a raw JSON object. Do not include markdown or explanations. " +
//                        "Analyze this activity: Type: %s, Duration: %d min, Calories: %d. " +
//                        "JSON structure: {\"analysis\":{\"overall\":\"...\",\"pace\":\"...\",\"heartRate\":\"...\",\"caloriesBurned\":\"...\"}, " +
//                        "\"improvements\":[{\"area\":\"...\",\"recommendation\":\"...\"}], " +
//                        "\"suggestions\":[{\"workout\":\"...\",\"description\":\"...\"}], " +
//                        "\"safety\":[\"...\"]}",
//                activity.getType(), activity.getDuration(), activity.getCaloriesBurned()
//        );
//    }
//}



//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.List;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//
//    private final GeminiService geminiService;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public Recommendation generateRecommendation(Activity activity) {
//        try {
//            // Mandatory delay to respect Gemini free tier limits (approx 15 requests per minute)
//            log.info("Waiting 10s before calling Gemini API for activity: {}", activity.getId());
//            Thread.sleep(10000);
//        } catch (InterruptedException e) {
//            Thread.currentThread().interrupt();
//        }
//
//        String prompt = createPromptForActivity(activity);
//        String aiResponse = geminiService.getAnswer(prompt);
//
//        if ("ERROR_RATE_LIMIT".equals(aiResponse) || "ERROR_GENERAL".equals(aiResponse)) {
//            log.warn("AI Service unavailable or rate limited for activity: {}", activity.getId());
//            return createDefaultRecommendation(activity);
//        }
//
//        return processAiResponse(activity, aiResponse);
//    }
//
//    private Recommendation processAiResponse(Activity activity, String aiResponse) {
//        try {
//            JsonNode rootNode = mapper.readTree(aiResponse);
//
//            // Extract text and clean Markdown formatting
//            String rawText = rootNode.path("candidates").get(0)
//                    .path("content").path("parts").get(0)
//                    .path("text").asText();
//
//            String jsonContent = rawText.replaceAll("```json", "")
//                    .replaceAll("```", "")
//                    .trim();
//
//            JsonNode analysisJson = mapper.readTree(jsonContent);
//            JsonNode analysisNode = analysisJson.path("analysis");
//
//            StringBuilder fullAnalysis = new StringBuilder();
//            addSection(fullAnalysis, analysisNode, "overall", "Overall: ");
//            addSection(fullAnalysis, analysisNode, "pace", "Pace: ");
//            addSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate: ");
//            addSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories: ");
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(fullAnalysis.toString().trim())
//                    .improvements(extractList(analysisJson.path("improvements"), "area", "recommendation"))
//                    .suggestions(extractList(analysisJson.path("suggestions"), "workout", "description"))
//                    .safety(extractSafety(analysisJson.path("safety")))
//                    .createdAt(LocalDateTime.now())
//                    .build();
//
//        } catch (Exception e) {
//            log.error("Failed to parse AI response for activity {}: {}", activity.getId(), e.getMessage());
//            return createDefaultRecommendation(activity);
//        }
//    }
//
//    private void addSection(StringBuilder sb, JsonNode node, String key, String prefix) {
//        if (!node.path(key).isMissingNode()) {
//            sb.append(prefix).append(node.path(key).asText()).append("\n\n");
//        }
//    }
//
//    private List<String> extractList(JsonNode node, String key1, String key2) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> {
//                String val1 = item.path(key1).asText();
//                String val2 = item.path(key2).asText();
//                if (!val1.isEmpty() && !val2.isEmpty()) {
//                    list.add(val1 + ": " + val2);
//                }
//            });
//        }
//        return list.isEmpty() ? Collections.singletonList("No specific details provided") : list;
//    }
//
//    private List<String> extractSafety(JsonNode node) {
//        List<String> list = new ArrayList<>();
//        if (node.isArray()) {
//            node.forEach(item -> list.add(item.asText()));
//        }
//        return list.isEmpty() ? Collections.singletonList("Follow standard safety protocols.") : list;
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId())
//                .userId(activity.getUserId())
//                .activityType(activity.getType())
//                .recommendation("Analysis pending. The AI system is currently rate-limited. Please refresh in a few moments.")
//                .improvements(Collections.singletonList("Syncing data..."))
//                .suggestions(Collections.singletonList("Please wait for the AI quota to reset."))
//                .safety(Arrays.asList("Stay hydrated", "Listen to your body"))
//                .createdAt(LocalDateTime.now())
//                .build();
//    }
//
//    private String createPromptForActivity(Activity activity) {
//        return String.format(
//                "Return ONLY a raw JSON object. Do not include markdown or explanations. " +
//                        "Analyze this activity: Type: %s, Duration: %d min, Calories: %d. " +
//                        "JSON structure: {\"analysis\":{\"overall\":\"...\",\"pace\":\"...\",\"heartRate\":\"...\",\"caloriesBurned\":\"...\"}, " +
//                        "\"improvements\":[{\"area\":\"...\",\"recommendation\":\"...\"}], " +
//                        "\"suggestions\":[{\"workout\":\"...\",\"description\":\"...\"}], " +
//                        "\"safety\":[\"...\"]}",
//                activity.getType(), activity.getDuration(), activity.getCaloriesBurned()
//        );
//    }
//}




//package com.fitness.aiservice.service;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fitness.aiservice.model.Activity;
//import com.fitness.aiservice.model.Recommendation;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.stereotype.Service;
//import java.time.LocalDateTime;
//import java.util.*;
//
//@Service
//@Slf4j
//@RequiredArgsConstructor
//public class ActivityAIService {
//    private final GeminiService geminiService;
//    private final ObjectMapper mapper = new ObjectMapper();
//
//    public Recommendation generateRecommendation(Activity activity) {
//        String prompt = "Analyze this activity: " + activity.getType() + ", " +
//                activity.getDuration() + " mins. Provide a brief fitness description.";
//
//        String aiResponse = geminiService.getAnswer(prompt);
//
//        if ("ERROR".equals(aiResponse)) {
//            return createDefaultRecommendation(activity);
//        }
//
//        try {
//            JsonNode rootNode = mapper.readTree(aiResponse);
//            // Navigate the exact path used by Gemini 2.0 Flash
//            String rawText = rootNode.at("/candidates/0/content/parts/0/text").asText();
//
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .activityType(activity.getType())
//                    .recommendation(rawText) // Use the direct text generated
//                    .improvements(Collections.singletonList("Consistent effort"))
//                    .suggestions(Collections.singletonList("Keep it up"))
//                    .safety(Collections.singletonList("Stay hydrated"))
//                    .createdAt(LocalDateTime.now())
//                    .build();
//        } catch (Exception e) {
//            log.error("Parsing failed, saving raw response instead: {}", e.getMessage());
//            return Recommendation.builder()
//                    .activityId(activity.getId())
//                    .userId(activity.getUserId())
//                    .recommendation("Analysis complete, but parsing failed. Check logs.")
//                    .createdAt(LocalDateTime.now())
//                    .build();
//        }
//    }
//
//    private Recommendation createDefaultRecommendation(Activity activity) {
//        return Recommendation.builder()
//                .activityId(activity.getId())
//                .recommendation("Service temporarily limited. Try again in 1 minute.")
//                .createdAt(LocalDateTime.now())
//                .build();
//    }
//}



package com.fitness.aiservice.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendation;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityAIService {
    private final GeminiService geminiService;

    public Recommendation generateRecommendation(Activity activity) {
        String prompt = createPromptForActivity(activity);
        String aiResponse = geminiService.getAnswer(prompt);
        log.info("RESPONSE FROM AI: {} ", aiResponse);
        return processAiResponse(activity, aiResponse);
    }

    private Recommendation processAiResponse(Activity activity, String aiResponse) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(aiResponse);

            JsonNode textNode = rootNode.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text");

            String jsonContent = textNode.asText()
                    .replaceAll("```json\\n","")
                    .replaceAll("\\n```", "")
                    .trim();

//            log.info("PARSED RESPONSE FROM AI: {} ", jsonContent);

            JsonNode analysisJson = mapper.readTree(jsonContent);
            JsonNode analysisNode = analysisJson.path("analysis");

            StringBuilder fullAnalysis = new StringBuilder();
            addAnalysisSection(fullAnalysis, analysisNode, "overall", "Overall:");
            addAnalysisSection(fullAnalysis, analysisNode, "pace", "Pace:");
            addAnalysisSection(fullAnalysis, analysisNode, "heartRate", "Heart Rate:");
            addAnalysisSection(fullAnalysis, analysisNode, "caloriesBurned", "Calories:");

            List<String> improvements = extractImprovements(analysisJson.path("improvements"));
            List<String> suggestions = extractSuggestions(analysisJson.path("suggestions"));
            List<String> safety = extractSafetyGuidelines(analysisJson.path("safety"));

            return Recommendation.builder()
                    .activityId(activity.getId())
                    .userId(activity.getUserId())
                    .activityType(activity.getType())
                    .recommendation(fullAnalysis.toString().trim())
                    .improvements(improvements)
                    .suggestions(suggestions)
                    .safety(safety)
                    .createdAt(LocalDateTime.now())
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            return createDefaultRecommendation(activity);
        }
    }

    private Recommendation createDefaultRecommendation(Activity activity) {
        return Recommendation.builder()
                .activityId(activity.getId())
                .userId(activity.getUserId())
                .activityType(activity.getType())
                .recommendation("Unable to generate detailed analysis")
                .improvements(Collections.singletonList("Continue with your current routine"))
                .suggestions(Collections.singletonList("Consider consulting a fitness professional"))
                .safety(Arrays.asList(
                        "Always warm up before exercise",
                        "Stay hydrated",
                        "Listen to your body"
                ))
                .createdAt(LocalDateTime.now())
                .build();
    }

    private List<String> extractSafetyGuidelines(JsonNode safetyNode) {
        List<String> safety = new ArrayList<>();
        if (safetyNode.isArray()) {
            safetyNode.forEach(item -> safety.add(item.asText()));
        }
        return safety.isEmpty() ?
                Collections.singletonList("Follow general safety guidelines") :
                safety;
    }

    private List<String> extractSuggestions(JsonNode suggestionsNode) {
        List<String> suggestions = new ArrayList<>();
        if (suggestionsNode.isArray()) {
            suggestionsNode.forEach(suggestion -> {
                String workout = suggestion.path("workout").asText();
                String description = suggestion.path("description").asText();
                suggestions.add(String.format("%s: %s", workout, description));
            });
        }
        return suggestions.isEmpty() ?
                Collections.singletonList("No specific suggestions provided") :
                suggestions;
    }

    private List<String> extractImprovements(JsonNode improvementsNode) {
        List<String> improvements = new ArrayList<>();
        if (improvementsNode.isArray()) {
            improvementsNode.forEach(improvement -> {
                String area = improvement.path("area").asText();
                String detail = improvement.path("recommendation").asText();
                improvements.add(String.format("%s: %s", area, detail));
            });
        }
        return improvements.isEmpty() ?
                Collections.singletonList("No specific improvements provided") :
                improvements;
    }

    private void addAnalysisSection(StringBuilder fullAnalysis, JsonNode analysisNode, String key, String prefix) {
        if (!analysisNode.path(key).isMissingNode()) {
            fullAnalysis.append(prefix)
                    .append(analysisNode.path(key).asText())
                    .append("\n\n");
        }
    }

    private String createPromptForActivity(Activity activity) {
        return String.format("""
        Analyze this fitness activity and provide detailed recommendations in the following EXACT JSON format:
        {
          "analysis": {
            "overall": "Overall analysis here",
            "pace": "Pace analysis here",
            "heartRate": "Heart rate analysis here",
            "caloriesBurned": "Calories analysis here"
          },
          "improvements": [
            {
              "area": "Area name",
              "recommendation": "Detailed recommendation"
            }
          ],
          "suggestions": [
            {
              "workout": "Workout name",
              "description": "Detailed workout description"
            }
          ],
          "safety": [
            "Safety point 1",
            "Safety point 2"
          ]
        }

        Analyze this activity:
        Activity Type: %s
        Duration: %d minutes
        Calories Burned: %d
        Additional Metrics: %s
        
        Provide detailed analysis focusing on performance, improvements, next workout suggestions, and safety guidelines.
        Ensure the response follows the EXACT JSON format shown above.
        """,
                activity.getType(),
                activity.getDuration(),
                activity.getCaloriesBurned(),
                activity.getAdditionalMetrics()
        );
    }
}