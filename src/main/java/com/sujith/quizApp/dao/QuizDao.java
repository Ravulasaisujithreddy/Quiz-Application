package com.sujith.quizApp.dao;

import com.sujith.quizApp.modal.Questions;
import com.sujith.quizApp.modal.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer> {


}
