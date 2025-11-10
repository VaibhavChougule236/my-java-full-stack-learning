package com.QuestionService.QuestionService.controller;

import com.QuestionService.QuestionService.entities.Question;
import com.QuestionService.QuestionService.services.QuestionServiceimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Question")
public class QuestionController {

    private final QuestionServiceimpl questionService;

    public QuestionController(QuestionServiceimpl questionService) {
        this.questionService = questionService;
    }

//    @GetMapping
//    public List<Question> getAllQuestions() {
//        return questionService.getAllQuestions();
//    }
@GetMapping
public List<Question> getAllQuestions() {
    List<Question> questions = questionService.getAllQuestions();
    questions.forEach(System.out::println); // log entity values
    return questions;
}

    @GetMapping("/{question_id}")
    public Question getById(@PathVariable("question_id") Long id){
        return questionService.get(id);
    }

    @PostMapping("/")
    public Question postQuestion(@RequestBody Question question){
        Question q=questionService.create(question);
        return q;
    }

}
