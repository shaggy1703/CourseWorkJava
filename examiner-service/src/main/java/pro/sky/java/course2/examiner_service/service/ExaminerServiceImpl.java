package pro.sky.java.course2.examiner_service.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.stereotype.Service;
import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.*;
import java.util.Random;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;
    private final Random random = new Random();

    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Количество вопросов должно быть положительным");
        }

        Collection<Question> allQuestions = questionService.getAllQuestions();

        if (allQuestions.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Нет доступных вопросов");
        }

        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Запрошено " + amount + " вопросов, но доступно только " + allQuestions.size());
        }

        List<Question> questionsList = new ArrayList<>(allQuestions);
        Collections.shuffle(questionsList, random);

        return questionsList.subList(0, amount);
    }
}