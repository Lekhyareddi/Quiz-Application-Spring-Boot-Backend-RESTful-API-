package com.Project.quizApp.controller;

import com.Project.quizApp.model.Question;
import com.Project.quizApp.model.QuestionWrapper;
import com.Project.quizApp.model.Response;
import com.Project.quizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    //Creating the quiz
    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title)
    {
      return quizService.createQuiz(category,numQ,title);
    }

    //Getting or displaying the question present in the quiz
    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer id)
    {
        return quizService.getQuizQuestions(id);
    }

    //Submitting the response or answers of quiz questions
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitResponse(@PathVariable Integer id,@RequestBody List<Response> response)
    {
        return quizService.calculateResult(id,response);
    }
}
