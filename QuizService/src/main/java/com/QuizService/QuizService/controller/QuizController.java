package com.QuizService.QuizService.controller;

import com.QuizService.QuizService.entities.Quiz;
import com.QuizService.QuizService.repositories.QuizRepository;
import com.QuizService.QuizService.services.QuizServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Quiz")
public class QuizController {
    private QuizServiceImpl quizService;

    public QuizController(QuizServiceImpl quizService){
        this.quizService=quizService;
    }

    @GetMapping("/")
    public List<Quiz> getAllQuiz(){
        System.out.println(quizService.getAll().toString());
        return  quizService.getAll();
    }
    @GetMapping("/{quiz_id}")
    public Quiz getById(@PathVariable("quiz_id") Long id){
        return quizService.getQuiz(id);
    }

    @PostMapping("/")
    public Quiz create(@RequestBody Quiz quiz){
        return quizService.create(quiz);
    }
}
