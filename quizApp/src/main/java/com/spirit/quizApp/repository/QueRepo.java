package com.spirit.quizApp.repository;

import com.spirit.quizApp.model.Questions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QueRepo extends JpaRepository<Questions,Integer> {
    List<Questions> findByCategory(String category);
    Questions findById(int id);

    @Query(value = "SELECT * FROM Questions as q where q.category=:category ORDER BY RAND() LIMIT :numQ",nativeQuery = true)
    List<Questions> FindRandomQuestionsByCategory(String category, int numQ);
}
