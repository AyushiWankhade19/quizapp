package com.example.quizapp.controller;

import com.example.quizapp.dto.QuizQuestionResponse;
import com.example.quizapp.dto.SubmitRequest;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.service.QuizService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService service;

    public QuizController(QuizService service) {
        this.service = service;
    }

    @GetMapping("/questions")
    public ResponseEntity<List<QuizQuestionResponse>> getQuestions() {
        return ResponseEntity.ok(service.getQuestionsForFrontend());
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Integer>> submitQuiz(@RequestBody SubmitRequest request) {
        return ResponseEntity.ok(service.calculateScore(request.getAnswers()));
    }

    @PostMapping("/question")
    public ResponseEntity<String> addQuestion(@RequestBody QuizQuestion question) {
        service.addQuestion(question);
        return ResponseEntity.ok("Question added successfully");
    }
}
