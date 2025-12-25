//package com.fitness.activityservice.model;
//
//public enum ActivityType {
//    RUNNING,
//    WALKING,
//    CYCLING,
//    SWIMMING,
//    WEIGHT_TRAINING,
//    YOGA,
//    HIIT,
//    CARDIO,
//    STRETCHING,
//    OTHER
//}


package com.fitness.activityservice.model;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum ActivityType {
    RUNNING,
    WALKING,
    CYCLING,
    SWIMMING,
    WEIGHT_TRAINING,
    YOGA,
    HIIT,
    CARDIO,
    STRETCHING,
    OTHER;

    @JsonCreator
    public static ActivityType fromString(String value) {
        if (value == null) return null;
        try {
            return ActivityType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return OTHER; // Fallback for unknown types
        }
    }
}