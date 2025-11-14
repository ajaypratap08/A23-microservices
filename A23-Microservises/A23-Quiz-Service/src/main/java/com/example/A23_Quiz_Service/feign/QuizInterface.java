package com.example.A23_Quiz_Service.feign;

import com.example.A23_Quiz_Service.model.QuestionWrapper;
import com.example.A23_Quiz_Service.model.Responce;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("A23-QUESTION-SERVICE")
public interface QuizInterface {

    //    Generate Question
    @GetMapping("/question/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz( @RequestParam String categoryName,
                                                              @RequestParam int numQuestions);
    //    getquestion/id
    @PostMapping("/question/getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds) ;
    //    getScore
    @PostMapping("/question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Responce> responces);
}
