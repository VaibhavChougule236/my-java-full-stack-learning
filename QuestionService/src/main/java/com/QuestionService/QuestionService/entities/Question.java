package com.QuestionService.QuestionService.entities;

//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import lombok.*;
//
//@Entity
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class Question {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long question_id;
//
//    private String question;
//
//    private Long quiz_id;
//}


import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;


@Entity
@Table(name = "question")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long question_id;
    private String question;
    private Long quiz_id;

    public Question() {}

    public Long getQuestion_id() { return question_id; }
    public void setQuestion_id(Long question_id) { this.question_id = question_id; }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public Long getQuiz_id() { return quiz_id; }
    public void setQuiz_id(Long quiz_id) { this.quiz_id = quiz_id; }


}
