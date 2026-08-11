package com.project.fitness.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.exception.ActivityNotFoundException;
import com.project.fitness.exception.UserNotFoundException;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.Users;
import com.project.fitness.repository.ActivityRepository;
import com.project.fitness.repository.RecommendationRepository;
import com.project.fitness.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class RecommendationService {

    private final UserRepository userRepository;
    private final ActivityRepository activityRepository;
    private final RecommendationRepository recommendationRepository; 

    public Recommendation generateRecommendation(RecommendationRequest request) {
        
        Users user = userRepository.findById(request.getUserId())
                .orElseThrow(() ->
                new UserNotFoundException("User not found"));

        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(() ->
                new ActivityNotFoundException("Activity not found"));
        
        Recommendation recommendation = Recommendation.builder()
                                                .user(user)
                                                .activity(activity) 
                                                .type(request.getType())
                                                .recommnedation(request.getRecommendation())
                                                .improvements(request.getImprovements())
                                                .suggestions(request.getSuggestions())
                                                .safety(request.getSafety())
                                                .build();       

        return recommendationRepository.save(recommendation);    
}

    public List<Recommendation> getUserRecommendations(String userId) {
        return recommendationRepository.findByUserId(userId);
    }

    public List<Recommendation> getActivityRecommendations(String activityId) {
        return recommendationRepository.findByActivityId(activityId);
    }

}
