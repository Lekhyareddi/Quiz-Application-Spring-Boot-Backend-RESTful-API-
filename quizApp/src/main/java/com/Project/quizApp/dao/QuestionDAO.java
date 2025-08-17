package com.Project.quizApp.dao;

import com.Project.quizApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.temporal.ValueRange;
import java.util.List;

@Repository
public interface QuestionDAO extends JpaRepository<Question,Integer> {
     List<Question> findByCategory(String category);

     @Query(value ="SELECT * FROM question q Where q.category=:category ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
    List<Question> fintRandomQuestionsByCategory(String category, int numQ);

}
