package pro.sky.java.course2.examiner_service.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JavaQuestionServiceTest {

    @InjectMocks
    private JavaQuestionServiceImpl javaQuestionService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void shouldAddQuestion() {
        String questionText = "What is Java?";
        String answerText = "Programming language";

        Question result = javaQuestionService.addQuestion(questionText, answerText);

        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
    }

    @Test
    void shouldRemoveQuestion() {
        String questionText = "What is Java?";
        String answerText = "Programming language";
        javaQuestionService.addQuestion(questionText, answerText);

        Question result = javaQuestionService.removeQuestion(questionText);

        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
        assertTrue(javaQuestionService.getAllQuestions().isEmpty());
    }

    @Test
    void shouldFindQuestion() {
        String questionText = "What is Java?";
        String answerText = "Programming language";
        javaQuestionService.addQuestion(questionText, answerText);

        Question result = javaQuestionService.findQuestion(questionText);

        assertNotNull(result);
        assertEquals(questionText, result.getQuestion());
        assertEquals(answerText, result.getAnswer());
    }

    @Test
    void shouldReturnNullWhenQuestionNotFound() {
        Question result = javaQuestionService.findQuestion("Non-existent question");
        assertNull(result);
    }

    @Test
    void shouldReturnAllQuestions() {
        javaQuestionService.addQuestion("Question 1", "Answer 1");
        javaQuestionService.addQuestion("Question 2", "Answer 2");

        Collection<Question> result = javaQuestionService.getAllQuestions();

        assertEquals(2, result.size());
    }

    @Test
    void shouldReturnRandomQuestion() {
        javaQuestionService.addQuestion("Question 1", "Answer 1");
        javaQuestionService.addQuestion("Question 2", "Answer 2");

        Question result = javaQuestionService.getRandomQuestion();

        assertNotNull(result);
        assertTrue(result.getQuestion().equals("Question 1") ||
                result.getQuestion().equals("Question 2"));
    }

    @Test
    void shouldThrowExceptionWhenGettingRandomQuestionFromEmptyList() {
        assertThrows(RuntimeException.class, () -> {
            javaQuestionService.getRandomQuestion();
        });
    }
}