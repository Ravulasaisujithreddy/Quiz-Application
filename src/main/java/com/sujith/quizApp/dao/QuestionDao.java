package com.sujith.quizApp.dao;

import com.sujith.quizApp.modal.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Questions,Integer> {

   List<Questions> findByCategory(String Category);
 @Query(value="SELECT * FROM questions q WHERE q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
   List<Questions> findQuizBycategory(String category, int numQ);
}
