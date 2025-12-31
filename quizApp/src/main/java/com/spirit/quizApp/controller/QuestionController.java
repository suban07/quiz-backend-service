package com.spirit.quizApp.controller;


import com.spirit.quizApp.model.Questions;
import com.spirit.quizApp.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    private QuestionService questionservice;
    public QuestionController(QuestionService questionservice){
        this.questionservice=questionservice;
    }
    @GetMapping("allQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions(){
//        ResponseEntity<List<Questions>> response = new ResponseEntity(questionservice.getAllQuestions(), HttpStatus.OK);
        return questionservice.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Questions>> getQuestionByCategory(@PathVariable String category){
        return questionservice.getQuestionByCategory(category);
    }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Questions que){

        return questionservice.addQuestion(que);
    }

    @PutMapping("update/{idd}")
    public ResponseEntity<Questions> updateQuestionById(@PathVariable("idd") int id,
                                        @RequestBody Questions que){
        return questionservice.updateQuestionById(id,que);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteQuestionById(@PathVariable int id){
        return questionservice.deleteQuestionById(id);
    }
}
