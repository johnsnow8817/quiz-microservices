package com.question.services.impl;

import com.question.entities.Question;
import com.question.repositories.QuestionRespository;
import com.question.services.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImpl implements QuestionService {

    private QuestionRespository questionRespository;

    public QuestionServiceImpl(QuestionRespository questionRespository) {
        this.questionRespository = questionRespository;
    }

    @Override
    public Question add(Question question) {
        return this.questionRespository.save(question);
    }

    @Override
    public Question getOne(Long id) {
        return this.questionRespository.findById(id).orElseThrow(() -> new RuntimeException("Question Not Found"));
    }

    @Override
    public List<Question> get() {
        return this.questionRespository.findAll();
    }

    @Override
    public List<Question> getQuestionByQuizId(Long quizId) {
        return this.questionRespository.findByQuizId(quizId);
    }
}
