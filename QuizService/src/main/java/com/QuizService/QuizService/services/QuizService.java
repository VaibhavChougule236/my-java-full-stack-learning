package com.QuizService.QuizService.services;

import com.QuizService.QuizService.entities.Quiz;
import com.QuizService.QuizService.repositories.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface QuizService {

    public List<Quiz> getAll();
    public Quiz getQuiz(Long id);

    public Quiz create(Quiz quiz);

}
