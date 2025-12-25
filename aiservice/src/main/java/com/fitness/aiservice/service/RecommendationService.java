//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class RecommendationService {
//    private final RecommendationRepository recommendationRepository;
//
//    public List<Recommendation> getUserRecommendation(String userId) {
//        return recommendationRepository.findByUserId(userId);
//    }
//
//    public Recommendation getActivityRecommendation(String activityId) {
//        return recommendationRepository.findByActivityId(activityId)
//                .orElseGet(() -> {
//                    // Return a pending recommendation instead of throwing an exception
//                    return Recommendation.builder()
//                            .activityId(activityId)
//                            .recommendation("PENDING")
//                            .build();
//                });
//    }
//}



package com.fitness.aiservice.service;

import com.fitness.aiservice.model.Recommendation;
import com.fitness.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommendationRepository recommendationRepository;

    public List<Recommendation> getUserRecommendation(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public Recommendation getActivityRecommendation(String activityId) {
        return recommendationRepository.findByActivityId(activityId)
                .orElseThrow(() -> new RuntimeException("No recommendation found for this activity: " + activityId));
    }
}

//package com.fitness.aiservice.service;
//
//import com.fitness.aiservice.model.Recommendation;
//import com.fitness.aiservice.repository.RecommendationRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//@RequiredArgsConstructor
//public class RecommendationService {
//    private final RecommendationRepository repository;
//
//    public Recommendation getActivityRecommendation(String activityId) {
//        return repository.findByActivityId(activityId)
//                .orElseGet(() -> {
//                    // Return a "PENDING" recommendation object instead of throwing an exception
//                    return Recommendation.builder()
//                            .activityId(activityId)
//                            .recommendation("PENDING")
//                            .build();
//                });
//    }
//
//    public List<Recommendation> getUserRecommendation(String userId) {
//    }
//}