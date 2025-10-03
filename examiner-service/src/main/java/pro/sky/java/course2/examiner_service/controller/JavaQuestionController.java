package pro.sky.java.course2.examiner_service.controller;

import org.springframework.web.bind.annotation.*;
import pro.sky.java.course2.examiner_service.domain.Question;
import pro.sky.java.course2.examiner_service.service.JavaQuestionService;

import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {

    private final JavaQuestionService javaQuestionService;

    public JavaQuestionController(JavaQuestionService javaQuestionService) {
        this.javaQuestionService = javaQuestionService;
    }

    @PostMapping("/add")
    public Question addQuestion(
            @RequestParam String question,
            @RequestParam String answer) {
        return javaQuestionService.addQuestion(question, answer);
    }

    @DeleteMapping("/remove")
    public Question removeQuestion(@RequestParam String question) {
        return javaQuestionService.removeQuestion(question);
    }

    @GetMapping
    public Collection<Question> getQuestions() {
        return javaQuestionService.getAllQuestions();
    }
}