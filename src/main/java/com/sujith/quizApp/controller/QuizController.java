package com.sujith.quizApp.controller;

import com.sujith.quizApp.modal.QuestionWrapper;
import com.sujith.quizApp.modal.Questions;
import com.sujith.quizApp.modal.Quiz;
import com.sujith.quizApp.service.QuizSerive;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizSerive quizSerive;
    @PostMapping("/create")
    public ResponseEntity<Quiz> createQuiz(@RequestParam String category , @RequestParam int numQ , @RequestParam String title){

        return quizSerive.createQuiz(category,numQ,title);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuiz(@PathVariable Integer id){
        return quizSerive.getQuizByID(id);
    }
}
