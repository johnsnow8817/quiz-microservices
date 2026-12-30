package com.quiz.controllers;


import com.quiz.entities.Quiz;
import com.quiz.services.QuestionClient;
import com.quiz.services.QuizService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private QuizService quizService;
    private QuestionClient questionClient;

    public QuizController(QuizService quizService, QuestionClient questionClient) {
        this.quizService = quizService;
        this.questionClient = questionClient;
    }

    @PostMapping
    public Quiz create(@RequestBody Quiz quiz) {
        return this.quizService.add(quiz);
    }

    @GetMapping
    public List<Quiz> get() {
        return this.quizService.get();
    }

    @GetMapping("/{id}")
    public Quiz getOne(@PathVariable Long id) {
        return this.quizService.get(id);
    }
}
