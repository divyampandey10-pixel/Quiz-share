package com.quiz.controller;

import com.quiz.dto.SubmitAnswerRequest;
import com.quiz.entity.Attempt;
import com.quiz.service.AttemptService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attempts")
public class AttemptController {

    private final AttemptService attemptService;

    public AttemptController(AttemptService attemptService) {
        this.attemptService = attemptService;
    }

    @PostMapping("/start/{quizId}")
    public ResponseEntity<Attempt> startAttempt(@PathVariable Long quizId, 
                                               Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(attemptService.startAttempt(quizId, email));
    }

    @PostMapping("/{id}/submit")
    public ResponseEntity<Attempt> submitAttempt(@PathVariable Long id, 
                                                 @Valid @RequestBody SubmitAnswerRequest request) {
        return ResponseEntity.ok(attemptService.submitAttempt(id, request));
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<Attempt> getResults(@PathVariable Long id) {
        return ResponseEntity.ok(attemptService.getAttemptResults(id));
    }

    @GetMapping("/history")
    public ResponseEntity<List<Attempt>> getUserHistory(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(attemptService.getUserHistory(email));
    }
}
