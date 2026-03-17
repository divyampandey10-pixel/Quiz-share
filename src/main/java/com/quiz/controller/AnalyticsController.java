package com.quiz.controller;

import com.quiz.entity.Attempt;
import com.quiz.repository.AttemptRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AttemptRepository attemptRepository;

    public AnalyticsController(AttemptRepository attemptRepository) {
        this.attemptRepository = attemptRepository;
    }

    @GetMapping("/quiz/{quizId}")
    @PreAuthorize("hasAnyRole('INSTRUCTOR', 'ADMIN')")
    public ResponseEntity<Map<String, Object>> getQuizAnalytics(@PathVariable Long quizId) {
        List<Attempt> attempts = attemptRepository.findByQuizId(quizId);
        
        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalAttempts", attempts.size());
        
        if (!attempts.isEmpty()) {
            double avgScore = attempts.stream()
                    .filter(a -> a.getScore() != null)
                    .mapToDouble(Attempt::getScore)
                    .average()
                    .orElse(0.0);
            
            double maxScore = attempts.stream()
                    .filter(a -> a.getScore() != null)
                    .mapToDouble(Attempt::getScore)
                    .max()
                    .orElse(0.0);
            
            double minScore = attempts.stream()
                    .filter(a -> a.getScore() != null)
                    .mapToDouble(Attempt::getScore)
                    .min()
                    .orElse(0.0);
            
            analytics.put("averageScore", avgScore);
            analytics.put("maxScore", maxScore);
            analytics.put("minScore", minScore);
        }
        
        return ResponseEntity.ok(analytics);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('INSTRUCTOR', 'ADMIN')")
    public ResponseEntity<Map<String, Object>> getUserAnalytics(@PathVariable Long userId) {
        List<Attempt> attempts = attemptRepository.findByUserIdOrderByStartedAtDesc(userId);
        
        Map<String, Object> analytics = new HashMap<>();
        analytics.put("totalAttempts", attempts.size());
        
        if (!attempts.isEmpty()) {
            double avgScore = attempts.stream()
                    .filter(a -> a.getScore() != null)
                    .mapToDouble(Attempt::getScore)
                    .average()
                    .orElse(0.0);
            
            analytics.put("averageScore", avgScore);
        }
        
        return ResponseEntity.ok(analytics);
    }
}
