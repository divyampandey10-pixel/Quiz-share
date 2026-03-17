package com.quiz.dto;

import com.quiz.entity.Question;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QuestionRequest {
    @NotBlank
    private String questionText;

    @NotNull
    private Question.QuestionType questionType;

    @NotBlank
    private String correctAnswer;

    private String options;
    private Integer points;
    private Integer orderNum;
}
