package com.project.fitness.service;

import org.springframework.stereotype.Service;

import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.exception.UserNotFoundException;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Users;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;


@Service
@RequiredArgsConstructor
public class ActivityService {
    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public ActivityResponse trackActivity(ActivityRequest request) {

       Users user = userRepository.findById(request.getUserId())
        .orElseThrow(() ->
                new UserNotFoundException("User not found"));

        // Activity activity = modelMapper.map(request, Activity.class);
        // activity.setUser(user);
        // activityRepository.save(activity);
        // return modelMapper.map(activity, ActivityResponse.class);

        // we are not using model mapper here because model mapper gets confused 

        Activity activity = Activity.builder()
            .user(user)
            .type(request.getType())
            .additionalMetrics(request.getAdditionalMetrics())
            .duration(request.getDuration())
            .caloriesBurned(request.getCaloriesBurned())
            .startTime(request.getStartTime())
            .build();

        Activity savedActivity = activityRepository.save(activity);

        return ActivityResponse.builder()
                .id(savedActivity.getId())
                .userId(savedActivity.getUser().getId())
                .type(savedActivity.getType())
                .additionalMetrics(savedActivity.getAdditionalMetrics())
                .duration(savedActivity.getDuration())
                .caloriesBurned(savedActivity.getCaloriesBurned())
                .startTime(savedActivity.getStartTime())
                .createdAt(savedActivity.getCreatedAt())
                .updatedAt(savedActivity.getUpdatedAt())
                .build();
    }

    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);
        return activities.stream()
                .map(activity -> ActivityResponse.builder()
                        .id(activity.getId())
                        .userId(activity.getUser().getId())
                        .type(activity.getType())
                        .additionalMetrics(activity.getAdditionalMetrics())
                        .duration(activity.getDuration())
                        .caloriesBurned(activity.getCaloriesBurned())
                        .startTime(activity.getStartTime())
                        .createdAt(activity.getCreatedAt())
                        .updatedAt(activity.getUpdatedAt())
                        .build())
                .collect(Collectors.toList());
        // List<Activity> activities = activityRepository.findByUserId(userId);
        // return activities.stream()
        //         .map(activity -> ActivityResponse.builder()
        //                 .id(activity.getId())
        //                 .userId(activity.getUser().getId())
        //                 .type(activity.getType())
        //                 .additionalMetrics(activity.getAdditionalMetrics())
        //                 .duration(activity.getDuration())
        //                 .caloriesBurned(activity.getCaloriesBurned())
        //                 .startTime(activity.getStartTime())
        //                 .createdAt(activity.getCreatedAt())
        //                 .updatedAt(activity.getUpdatedAt())
        //                 .build())
        //         .collect(Collectors.toList());
    }
}
