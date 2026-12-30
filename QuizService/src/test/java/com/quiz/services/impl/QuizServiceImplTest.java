package com.quiz.services.impl;

import com.quiz.entities.Question;
import com.quiz.entities.Quiz;
import com.quiz.repositories.QuizRepository;
import com.quiz.services.QuestionClient;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class QuizServiceImplTest {

    @Mock
    private QuizRepository quizRepository;

    @Mock
    private QuestionClient questionClient;

    @InjectMocks
    private QuizServiceImpl quizService;


    @Test
    void getById_shouldReturnQuizWithQuestions() {
        // 1. Arrange (prepare fake date and stub mocks)

        Quiz quiz = new Quiz(1L, "JAVA QUIZ", null);
        List<Question> questions = List.of(new Question(1L, "What is Java?", 1L));

        when(quizRepository.findById(1L)).thenReturn(Optional.of(quiz));
        when(questionClient.getQuestionByQuizId(1L)).thenReturn(questions);

        // 2. Act(call the real method under test)
        Quiz result = quizService.get(1L);

        // 3. Assert (verify output & mock interactions)
        assertEquals("JAVA QUIZ", result.getTitle());
        assertEquals(1, result.getQuestions().size());
        assertEquals("What is Java?", result.getQuestions().get(0).getQuestion());

        verify(quizRepository, times(1)).findById(1L);
        verify(questionClient, times(1)).getQuestionByQuizId(1L);
    }

    @Test
    void getById_whenQuizMissing_shouldThrowExceptionAndSkipFeignCall() {
        when(quizRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class, () -> quizService.get(99L));

        assertEquals("Quiz Not Found", ex.getMessage());
        verifyNoInteractions(questionClient); // Feign must NOT be called if quiz doesn't exist
    }
}
