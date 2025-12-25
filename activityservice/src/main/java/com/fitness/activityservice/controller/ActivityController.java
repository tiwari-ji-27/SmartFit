//package com.fitness.activityservice.controller;
//
//import com.fitness.activityservice.dto.ActivityRequest;
//import com.fitness.activityservice.dto.ActivityResponse;
//import com.fitness.activityservice.service.ActivityService;
////import lombok.AllArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/activities")
//@AllArgsConstructor
//public class ActivityController {
//
//    private ActivityService activityService;
//
//    @PostMapping
//    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request, @RequestHeader("X-User-ID") String userId){
//        if (userId != null) {
//            request.setUserId(userId);
//        }
//        return ResponseEntity.ok(activityService.trackActivity(request));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader("X-User-ID") String userId){
//        return ResponseEntity.ok(activityService.getUserActivities(userId));
//    }
//
//
//    @GetMapping("/{activityId}")
//    public ResponseEntity<ActivityResponse> getActivity(@PathVariable String activityId){
//        return ResponseEntity.ok(activityService.getActivityById(activityId));
//    }
//}

//package com.fitness.activityservice.controller;
//
//import com.fitness.activityservice.dto.ActivityRequest;
//import com.fitness.activityservice.dto.ActivityResponse;
//import com.fitness.activityservice.service.ActivityService;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
///**
// * REST Controller for managing fitness activities.
// * The @RequestMapping aligns with the Gateway predicate: /api/activities/**
// */
//@RestController
//@RequestMapping("/api/activities")
//@RequiredArgsConstructor
//@Slf4j
//public class ActivityController {
//
//    private final ActivityService activityService;
//
//    /**
//     * Track a new activity.
//     * The X-User-ID header is typically injected by the API Gateway after authentication.
//     */
//    @PostMapping
//    public ResponseEntity<ActivityResponse> trackActivity(
//            @RequestBody ActivityRequest request,
//            @RequestHeader(value = "X-User-ID", required = false) String userId) {
//
//        log.info("Received request to track activity for User: {}", userId);
//
//        if (userId != null) {
//            request.setUserId(userId);
//        } else if (request.getUserId() == null) {
//            log.warn("Activity tracking failed: Missing User ID in header and body.");
//            return ResponseEntity.badRequest().build();
//        }
//
//        return ResponseEntity.ok(activityService.trackActivity(request));
//    }
//
//    /**
//     * Retrieve all activities for a specific user.
//     */
//    @GetMapping
//    public ResponseEntity<List<ActivityResponse>> getUserActivities(
//            @RequestHeader(value = "X-User-ID", required = false) String userId) {
//
//        if (userId == null) {
//            log.warn("GET Activities failed: Missing X-User-ID header.");
//            return ResponseEntity.status(401).build(); // Unauthorized if no user context
//        }
//
//        log.info("Fetching activities for User: {}", userId);
//        return ResponseEntity.ok(activityService.getUserActivities(userId));
//    }
//
//    /**
//     * Retrieve a specific activity by its ID.
//     */
//    @GetMapping("/{activityId}")
//    public ResponseEntity<ActivityResponse> getActivity(@PathVariable String activityId) {
//        log.info("Fetching details for Activity ID: {}", activityId);
//        return ResponseEntity.ok(activityService.getActivityById(activityId));
//    }
//}



package com.fitness.activityservice.controller;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.service.ActivityService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class ActivityController {

    private ActivityService activityService;

    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(@RequestBody ActivityRequest request, @RequestHeader("X-User-ID") String userId){
        if (userId != null) {
            request.setUserId(userId);
        }
        return ResponseEntity.ok(activityService.trackActivity(request));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(@RequestHeader("X-User-ID") String userId){
        return ResponseEntity.ok(activityService.getUserActivities(userId));
    }


    @GetMapping("/{activityId}")
    public ResponseEntity<ActivityResponse> getActivity(@PathVariable String activityId){
        return ResponseEntity.ok(activityService.getActivityById(activityId));
    }
}