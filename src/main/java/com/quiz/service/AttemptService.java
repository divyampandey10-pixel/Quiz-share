package com.quiz.service;

import com.quiz.dto.SubmitAnswerRequest;
import com.quiz.entity.*;
import com.quiz.repository.AttemptRepository;
import com.quiz.repository.QuizRepository;
import com.quiz.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttemptService {

    private final AttemptRepository attemptRepository;
    private final QuizRepository quizRepository;
    private final UserRepository userRepository;

    public AttemptService(AttemptRepository attemptRepository, QuizRepository quizRepository, 
                         UserRepository userRepository) {
        this.attemptRepository = attemptRepository;
        this.quizRepository = quizRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Attempt startAttempt(Long quizId, String email) {
        Quiz quiz = quizRepository.findById(quizId)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
        
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Attempt attempt = new Attempt();
        attempt.setQuiz(quiz);
        attempt.setUser(user);
        attempt.setStartedAt(LocalDateTime.now());

        return attemptRepository.save(attempt);
    }

    @Transactional
    public Attempt submitAttempt(Long attemptId, SubmitAnswerRequest request) {
        Attempt attempt = attemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Attempt not found"));

        if (attempt.getSubmittedAt() != null) {
            throw new RuntimeException("Attempt already submitted");
        }

        attempt.setSubmittedAt(LocalDateTime.now());

        int totalPoints = 0;
        double earnedPoints = 0;

        for (SubmitAnswerRequest.AnswerSubmission submission : request.getAnswers()) {
            Question question = attempt.getQuiz().getQuestions().stream()
                    .filter(q -> q.getId().equals(submission.getQuestionId()))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Question not found"));

            totalPoints += question.getPoints();

            Answer answer = new Answer();
            answer.setAttempt(attempt);
            answer.setQuestion(question);
            answer.setAnswerText(submission.getAnswerText());

            boolean isCorrect = checkAnswer(question, submission.getAnswerText());
            answer.setIsCorrect(isCorrect);
            answer.setPointsEarned(isCorrect ? (double) question.getPoints() : 0.0);

            earnedPoints += answer.getPointsEarned();
            attempt.getAnswers().add(answer);
        }

        attempt.setTotalPoints(totalPoints);
        attempt.setScore(totalPoints > 0 ? (earnedPoints / totalPoints) * 100 : 0);

        return attemptRepository.save(attempt);
    }

    private boolean checkAnswer(Question question, String userAnswer) {
        if (userAnswer == null) return false;
        
        String correctAnswer = question.getCorrectAnswer().trim();
        String submittedAnswer = userAnswer.trim();

        if (question.getQuestionType() == Question.QuestionType.SHORT_ANSWER) {
            return correctAnswer.equalsIgnoreCase(submittedAnswer);
        }

        return correctAnswer.equals(submittedAnswer);
    }

    public Attempt getAttemptResults(Long attemptId) {
        return attemptRepository.findById(attemptId)
                .orElseThrow(() -> new RuntimeException("Attempt not found"));
    }

    public List<Attempt> getUserHistory(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        return attemptRepository.findByUserIdOrderByStartedAtDesc(user.getId());
    }
}
