package com.quiz.service;

import com.quiz.dto.QuestionRequest;
import com.quiz.dto.QuizRequest;
import com.quiz.entity.Question;
import com.quiz.entity.Quiz;
import com.quiz.entity.User;
import com.quiz.repository.QuizRepository;
import com.quiz.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class QuizService {

    private final QuizRepository quizRepository;
    private final UserRepository userRepository;

    public QuizService(QuizRepository quizRepository, UserRepository userRepository) {
        this.quizRepository = quizRepository;
        this.userRepository = userRepository;
    }

    public List<Quiz> getAllQuizzes() {
        return quizRepository.findAll();
    }

    public Quiz getQuizById(Long id) {
        return quizRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Quiz not found"));
    }

    @Transactional
    public Quiz createQuiz(QuizRequest request, String email) {
        User instructor = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Quiz quiz = new Quiz();
        quiz.setTitle(request.getTitle());
        quiz.setDescription(request.getDescription());
        quiz.setTimeLimit(request.getTimeLimit());
        quiz.setInstructor(instructor);

        if (request.getQuestions() != null) {
            for (QuestionRequest qr : request.getQuestions()) {
                Question question = new Question();
                question.setQuiz(quiz);
                question.setQuestionText(qr.getQuestionText());
                question.setQuestionType(qr.getQuestionType());
                question.setCorrectAnswer(qr.getCorrectAnswer());
                question.setOptions(qr.getOptions());
                question.setPoints(qr.getPoints() != null ? qr.getPoints() : 1);
                question.setOrderNum(qr.getOrderNum());
                quiz.getQuestions().add(question);
            }
        }

        return quizRepository.save(quiz);
    }

    @Transactional
    public Quiz updateQuiz(Long id, QuizRequest request) {
        Quiz quiz = getQuizById(id);
        quiz.setTitle(request.getTitle());
        quiz.setDescription(request.getDescription());
        quiz.setTimeLimit(request.getTimeLimit());

        quiz.getQuestions().clear();
        if (request.getQuestions() != null) {
            for (QuestionRequest qr : request.getQuestions()) {
                Question question = new Question();
                question.setQuiz(quiz);
                question.setQuestionText(qr.getQuestionText());
                question.setQuestionType(qr.getQuestionType());
                question.setCorrectAnswer(qr.getCorrectAnswer());
                question.setOptions(qr.getOptions());
                question.setPoints(qr.getPoints() != null ? qr.getPoints() : 1);
                question.setOrderNum(qr.getOrderNum());
                quiz.getQuestions().add(question);
            }
        }

        return quizRepository.save(quiz);
    }

    public void deleteQuiz(Long id) {
        quizRepository.deleteById(id);
    }
}
