package com.sujith.quizApp.service;

import com.sujith.quizApp.modal.Questions;
import com.sujith.quizApp.dao.QuestionDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionDao questionDao;


    public List<Questions> getAllquestions() {
        return questionDao.findAll();
    }

    public List<Questions> getQuestionsByCategory(String category) {
        return questionDao.findByCategory(category);
    }


    public ResponseEntity<String> addQuestion(Questions question) {
        questionDao.save(question);

        return new ResponseEntity<>("sucess", HttpStatus.CREATED);
    }
}
