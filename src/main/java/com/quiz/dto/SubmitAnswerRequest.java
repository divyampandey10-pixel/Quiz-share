package com.quiz.dto;

import lombok.Data;
import java.util.List;

@Data
public class SubmitAnswerRequest {
    private List<AnswerSubmission> answers;

    @Data
    public static class AnswerSubmission {
        private Long questionId;
        private String answerText;
    }
}
