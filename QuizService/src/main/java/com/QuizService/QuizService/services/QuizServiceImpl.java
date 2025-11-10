package com.QuizService.QuizService.services;

import com.QuizService.QuizService.entities.Quiz;
import com.QuizService.QuizService.repositories.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuizServiceImpl implements QuizService{

    private QuizRepository quizRepository;
    public QuizServiceImpl(QuizRepository quizRepository){
        this.quizRepository=quizRepository;
    }
    public List<Quiz> getAll() {
        return quizRepository.findAll();
    }

    public Quiz getQuiz(Long id) {
        return quizRepository.findById(id).orElseThrow(() -> new RuntimeException("Quiz Not Found"));
    }

    public Quiz create(Quiz quiz) {
        return quizRepository.save(quiz);
    }
}
