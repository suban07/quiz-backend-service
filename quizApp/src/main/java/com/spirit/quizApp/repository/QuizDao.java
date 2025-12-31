package com.spirit.quizApp.repository;

import com.spirit.quizApp.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

import java.net.InterfaceAddress;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
