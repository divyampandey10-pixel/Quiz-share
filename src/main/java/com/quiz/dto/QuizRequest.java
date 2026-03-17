package com.quiz.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.util.List;

@Data
public class QuizRequest {
    @NotBlank
    private String title;
    
    private String description;
    private Integer timeLimit;
    private List<QuestionRequest> questions;
}
