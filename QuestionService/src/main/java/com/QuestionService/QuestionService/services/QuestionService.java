package com.QuestionService.QuestionService.services;

import com.QuestionService.QuestionService.entities.Question;

import java.util.List;

public interface QuestionService {

    public List<Question> getAllQuestions();
    public Question get(Long id);

    public Question create(Question question);

}
