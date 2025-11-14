package com.example.A22_QuizApp.service;

import com.example.A22_QuizApp.dao.QuestionDao;
import com.example.A22_QuizApp.dao.QuizDao;
import com.example.A22_QuizApp.model.Question;
import com.example.A22_QuizApp.model.QuestionWrapper;
import com.example.A22_QuizApp.model.Quiz;
import com.example.A22_QuizApp.model.Responce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizService {
    @Autowired
    QuizDao quizDao;
    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
        try {
            List<Question> questions = questionDao.findRandomQuestionsByCategory(category, numQ);
            Quiz quiz = new Quiz();
            quiz.setTitle(title);
            quiz.setQuestions(questions);
            quizDao.save(quiz);
            return new ResponseEntity<>("Quiz created successfully with title: " + title,
                    HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Error occurred while creating the quiz",
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
        List<QuestionWrapper> questionsForUser = new ArrayList<>();
       try{
           Optional<Quiz> quiz = quizDao.findById(id);
           List<Question> questionfromDB = quiz.get().getQuestions();
           for(Question q : questionfromDB){
               QuestionWrapper qw = new QuestionWrapper(
                       q.getId(),
                       q.getQuestionTitle(),
                       q.getOption1(),
                       q.getOption2(),
                       q.getOption3(),
                       q.getOption4()
               );
               questionsForUser.add(qw);
           }
           return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
       }catch (Exception e){
           e.printStackTrace();
           return new ResponseEntity<>(questionsForUser,HttpStatus.NOT_FOUND);
       }
    }


    public ResponseEntity<Integer> calculateResult(Integer id, List<Responce> responses) {
        Optional<Quiz> optionalQuiz = quizDao.findById(id);
        if (!optionalQuiz.isPresent()) {
            return new ResponseEntity<>(0, HttpStatus.NOT_FOUND);
        }

        Quiz quiz = optionalQuiz.get();
        List<Question> questions = quiz.getQuestions();
        int right = 0;

        int n = Math.min(responses.size(), questions.size());
        for (int i = 0; i < n; i++) {
            if (responses.get(i).getResponce().equals(questions.get(i).getRightAnswer())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
