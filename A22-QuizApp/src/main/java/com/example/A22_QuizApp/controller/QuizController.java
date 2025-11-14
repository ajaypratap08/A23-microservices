package com.example.A22_QuizApp.controller;

import com.example.A22_QuizApp.dao.QuestionDao;
import com.example.A22_QuizApp.model.Question;
import com.example.A22_QuizApp.model.QuestionWrapper;
import com.example.A22_QuizApp.model.Responce;
import com.example.A22_QuizApp.service.QuestionService;
import com.example.A22_QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ, @RequestParam String title){
        return quizService.createQuiz(category,numQ,title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> get(@PathVariable int id){
        return quizService.getQuizQuestions(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable int id, @RequestBody List<Responce> responses) {
        return quizService.calculateResult(id, responses);
    }



}
