package com.question.services;

import com.question.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionService {

    Question add(Question question);
    Question getOne(Long id);
    List<Question> get();
    List<Question> getQuestionByQuizId(Long quizId);
}
