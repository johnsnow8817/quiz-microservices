package com.quiz.controllers;

import com.quiz.entities.Question;
import com.quiz.entities.Quiz;
import com.quiz.services.QuestionClient;
import com.quiz.services.QuizService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(QuizController.class)
class QuizControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private QuizService quizService;

    @MockitoBean
    private QuestionClient questionClient; // Required by QuizController constructor

    @Test
    void getOne_shouldReturnQuizJson() throws Exception {
        Quiz quiz = new Quiz(1L, "JAVA QUIZ",
                List.of(new Question(1L, "What is Java?", 1L)));

        when(quizService.get(1L)).thenReturn(quiz);

        mockMvc.perform(get("/quiz/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("JAVA QUIZ"))
                .andExpect(jsonPath("$.questions[0].question").value("What is Java?"));
    }

    @Test
    void create_shouldReturnSavedQuiz() throws Exception {
        Quiz saved = new Quiz(10L, "Spring Quiz", null);
        when(quizService.add(any(Quiz.class))).thenReturn(saved);

        mockMvc.perform(post("/quiz")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Spring Quiz\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.title").value("Spring Quiz"));
    }
}