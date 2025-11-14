package com.example.A23_Quiz_Service.service;


import com.example.A23_Quiz_Service.dao.QuizDao;
import com.example.A23_Quiz_Service.feign.QuizInterface;
import com.example.A23_Quiz_Service.model.QuestionWrapper;
import com.example.A23_Quiz_Service.model.Quiz;
import com.example.A23_Quiz_Service.model.Responce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuizInterface quizInterface;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
//        try {
            List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestionsIds(questions);
            quizDao.save(quiz);
            return new ResponseEntity<>("Quiz created successfully with title: " + title,
                    HttpStatus.CREATED);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return new ResponseEntity<>("Error occurred while creating the quiz",
//                    HttpStatus.INTERNAL_SERVER_ERROR);
//        }

    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
            Optional<Quiz> quiz = quizDao.findById(id);
            List<Integer> questionsIds = quiz.get().getQuestionsIds();
            ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionsIds);
            return questions;
    }


    public ResponseEntity<Integer> calculateResult(Integer id, List<Responce> responses) {
        ResponseEntity<Integer> correct = quizInterface.getScore(responses);
        return correct;
    }
}
