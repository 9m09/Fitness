package com.project.fitness.dto;

import java.time.LocalDateTime;
import java.util.Map;

import org.hibernate.boot.internal.Abstract;

import com.project.fitness.enums.ActivityType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ActivityRequest {
    private ActivityType type; 
    private String userId;   
    private Map<String, Object> additionalMetrics; 
    private Integer duration; 
    private Integer caloriesBurned; 
    private LocalDateTime startTime;
}
