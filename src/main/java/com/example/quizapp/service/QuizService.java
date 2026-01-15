package com.example.quizapp.service;

import com.example.quizapp.dto.QuizQuestionResponse;
import com.example.quizapp.model.QuizQuestion;
import com.example.quizapp.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    private final QuizRepository repository;

    public QuizService(QuizRepository repository) {
        this.repository = repository;
    }

    public List<QuizQuestionResponse> getQuestionsForFrontend() {
        List<QuizQuestion> questions = repository.findAll();
        List<QuizQuestionResponse> response = new ArrayList<>();

        for (QuizQuestion q : questions) {
            QuizQuestionResponse dto = new QuizQuestionResponse();
            dto.setId(q.getId());
            dto.setQuestion(q.getQuestion());
            dto.setOptions(List.of(
                    q.getOptionA(),
                    q.getOptionB(),
                    q.getOptionC(),
                    q.getOptionD()
            ));
            response.add(dto);
        }
        return response;
    }

    public Map<String, Integer> calculateScore(Map<Integer, String> answers) {
        int score = 0;

        for (Map.Entry<Integer, String> entry : answers.entrySet()) {
            QuizQuestion q = repository.findById(entry.getKey());
            if (q.getCorrectOption().equalsIgnoreCase(entry.getValue())) {
                score++;
            }
        }

        Map<String, Integer> result = new HashMap<>();
        result.put("score", score);
        result.put("total", answers.size());
        return result;
    }

    public void addQuestion(QuizQuestion q) {
        repository.save(q);
    }
}
