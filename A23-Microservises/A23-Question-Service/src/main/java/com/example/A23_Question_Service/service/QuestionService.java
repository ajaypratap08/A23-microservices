package com.example.A23_Question_Service.service;


import com.example.A23_Question_Service.dao.QuestionDao;
import com.example.A23_Question_Service.model.Question;
import com.example.A23_Question_Service.model.QuestionWrapper;
import com.example.A23_Question_Service.model.Responce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestion() {
       try{
           return new ResponseEntity<>(questionDao.findAll(),HttpStatus.OK);
       }catch (Exception e){
           e.printStackTrace();
       }
        return new ResponseEntity<>(questionDao.findAll(),HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category),HttpStatus.OK);
        }catch (Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);

    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionDao.save(question);
        return new ResponseEntity<>("success",HttpStatus.CREATED);
    }

    public ResponseEntity<String> deleteById(int id) {
        if (questionDao.existsById(id)) {
            questionDao.deleteById(id);
            return new ResponseEntity<>("Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Question Not found", HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<String> updateById(int id, Question question) {
        if (questionDao.existsById(id)) {
            Question oldData = questionDao.findById(id).get();
            oldData.setCategory(question.getCategory());
            oldData.setOption1(question.getOption1());
            oldData.setOption2(question.getOption2());
            oldData.setOption3(question.getOption3());
            oldData.setOption4(question.getOption4());
            oldData.setQuestionTitle(question.getQuestionTitle());
            oldData.setRightAnswer(question.getRightAnswer());
            oldData.setDifficultyLevel(question.getDifficultyLevel());
            questionDao.save(oldData);
            return new ResponseEntity<>("Question updated successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Question not found", HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, int numQuestions) {
        List<Integer> questions = questionDao.findRandomQuestionsByCategory(categoryName, numQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();
        // Fetch questions by their IDs
        for (int id : questionIds) {
            questionDao.findById(id).ifPresent(questions::add);
        }
        // Transform Question entities to QuestionWrapper DTOs
        for (Question question : questions) {
            QuestionWrapper wrapper = new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrappers.add(wrapper);
        }
        return new ResponseEntity<>(wrappers, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Responce> responces) {
        int right = 0;
        // Compare each user response with the correct answer
        for(Responce responce : responces) {
            Question question = questionDao.findById(responce.getId()).get();
            if(responce.getResponce().equals(question.getRightAnswer()))
                right++;
        }
        return new ResponseEntity<>(right, HttpStatus.OK);
    }
}
