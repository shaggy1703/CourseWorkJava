package pro.sky.java.course2.examiner_service.service;

import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}