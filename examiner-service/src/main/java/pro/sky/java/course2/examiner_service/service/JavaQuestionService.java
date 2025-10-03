package pro.sky.java.course2.examiner_service.service;

import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.Collection;

public interface JavaQuestionService {
    Question addQuestion(String question, String answer);

    Question removeQuestion(String question);

    Collection<Question> getAllQuestions();

    Question findQuestion(String question);

    Question getRandomQuestion();
}