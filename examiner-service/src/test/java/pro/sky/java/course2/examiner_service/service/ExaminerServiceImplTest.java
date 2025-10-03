package pro.sky.java.course2.examiner_service.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExaminerServiceImplTest {

    @Mock
    private QuestionService questionService;

    private ExaminerServiceImpl examinerService;

    @BeforeEach
    void setUp() {
        examinerService = new ExaminerServiceImpl(questionService);
    }

    @Test
    void shouldReturnRandomQuestions() {
        Question q1 = new Question("Question 1", "Answer 1");
        Question q2 = new Question("Question 2", "Answer 2");
        Question q3 = new Question("Question 3", "Answer 3");

        when(questionService.getAllQuestions()).thenReturn(Arrays.asList(q1, q2, q3));

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.contains(q1) || result.contains(q2) || result.contains(q3));
        verify(questionService).getAllQuestions();
    }

    @Test
    void shouldThrowExceptionWhenAmountIsZero() {
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(0);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsNegative() {
        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(-1);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
    }

    @Test
    void shouldThrowExceptionWhenAmountIsGreaterThanAvailableQuestions() {
        Question q1 = new Question("Question 1", "Answer 1");
        Question q2 = new Question("Question 2", "Answer 2");

        when(questionService.getAllQuestions()).thenReturn(Arrays.asList(q1, q2));

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(5);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("Запрошено 5 вопросов, но доступно только 2"));
    }

    @Test
    void shouldThrowExceptionWhenNoQuestionsAvailable() {
        when(questionService.getAllQuestions()).thenReturn(Collections.emptyList());

        ResponseStatusException exception = assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(1);
        });

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        assertTrue(exception.getMessage().contains("Нет доступных вопросов"));
    }

    @Test
    void shouldReturnAllQuestionsWhenAmountEqualsAvailableQuestions() {
        Question q1 = new Question("Question 1", "Answer 1");
        Question q2 = new Question("Question 2", "Answer 2");

        when(questionService.getAllQuestions()).thenReturn(Arrays.asList(q1, q2));

        Collection<Question> result = examinerService.getQuestions(2);

        assertEquals(2, result.size());
        assertTrue(result.containsAll(Arrays.asList(q1, q2)));
    }
}