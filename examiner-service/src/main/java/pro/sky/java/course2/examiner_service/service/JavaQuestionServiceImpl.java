package pro.sky.java.course2.examiner_service.service;

import org.springframework.stereotype.Service;
import pro.sky.java.course2.examiner_service.domain.Question;

import java.util.*;
import java.util.Random;

@Service
public class JavaQuestionServiceImpl implements JavaQuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public Question addQuestion(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }

    @Override
    public Question removeQuestion(String question) {
        for (Question q : questions) {
            if (q.getQuestion().equals(question)) {
                questions.remove(q);
                return q;
            }
        }
        return null;
    }

    @Override
    public Collection<Question> getAllQuestions() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question findQuestion(String question) {
        for (Question q : questions) {
            if (q.getQuestion().equals(question)) {
                return q;
            }
        }
        return null;
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            throw new RuntimeException("Нет доступных вопросов");
        }

        List<Question> questionList = new ArrayList<>(questions);
        int randomIndex = random.nextInt(questionList.size());
        return questionList.get(randomIndex);
    }
}