package com.QuestionService.QuestionService.services;

import com.QuestionService.QuestionService.entities.Question;
import com.QuestionService.QuestionService.repositories.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class QuestionServiceimpl implements QuestionService{

    private final QuestionRepository questionRepository;

    public QuestionServiceimpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }
    @Override
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }
    @Override
    public Question get(Long id) {
        return questionRepository.findById(id).orElseThrow(() -> new RuntimeException(" Questions Not found"));
    }

    @Override
    public Question create(Question question) {
        return questionRepository.save(question);
    }



}
