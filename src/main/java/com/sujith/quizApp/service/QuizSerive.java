package com.sujith.quizApp.service;

import com.sujith.quizApp.dao.QuestionDao;
import com.sujith.quizApp.dao.QuizDao;
import com.sujith.quizApp.modal.QuestionWrapper;
import com.sujith.quizApp.modal.Questions;
import com.sujith.quizApp.modal.Quiz;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuizSerive {

    @Autowired
    QuizDao quizDao;

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<Quiz> createQuiz(String category, int numQ, String title) {
        List<Questions> questions= questionDao.findQuizBycategory(category,numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionsList(questions);
        quizDao.save(quiz);
        return new ResponseEntity<>(quiz, HttpStatus.CREATED);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuizByID(Integer id) {
        Optional<Quiz> quiz=quizDao.findById(id);
        List<Questions> questionsDb=quiz.get().getQuestionsList();
        List<QuestionWrapper> questionsForUser = new ArrayList<>();
        for(Questions q:questionsDb){
            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionText(),q.getOptionA(),q.getOptionB(),q.getOptionC(),q.getOptionD());
            System.out.println(qw);
            questionsForUser.add(qw);
        }
        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }
}
