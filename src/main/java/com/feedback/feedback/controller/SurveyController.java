package com.feedback.feedback.controller;

import com.feedback.feedback.model.Answer;
import com.feedback.feedback.model.Response;
import com.feedback.feedback.repository.AnswerRepository;
import com.feedback.feedback.repository.QuestionRepository;
import com.feedback.feedback.repository.ResponseRepository;
import com.feedback.feedback.repository.SurveyRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpServletResponse;


import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Controller
public class SurveyController {

    private final SurveyRepository surveyRepository;
    private final QuestionRepository questionRepository;
    private final ResponseRepository responseRepository;
    private final AnswerRepository answerRepository;

    public SurveyController(SurveyRepository surveyRepository,
                            QuestionRepository questionRepository,
                            ResponseRepository responseRepository,
                            AnswerRepository answerRepository) {
        this.surveyRepository = surveyRepository;
        this.questionRepository = questionRepository;
        this.responseRepository = responseRepository;
        this.answerRepository = answerRepository;
    }

    // LANDING
    @GetMapping("/")
    public String landing() {
        return "landing";
    }

    // ENCUESTA
    @GetMapping("/survey")
    public String survey(Model model) {
        var surveys = surveyRepository.findAll();
        if (!surveys.isEmpty()) {
            var survey = surveys.get(0);
            model.addAttribute("survey", survey);
            model.addAttribute("questions", questionRepository.findBySurveyId(survey.getId()));
        }
        return "survey";
    }

    // GUARDAR RESPUESTAS
    @PostMapping("/submit")
    public String submit(@RequestParam Long surveyId,
                         @RequestParam("questionId") Long[] questionIds,
                         @RequestParam("answer") String[] answers) {

        Response response = new Response();
        response.setSurvey(surveyRepository.findById(surveyId).get());
        response.setTokenSesion(UUID.randomUUID().toString());
        responseRepository.save(response);

        for (int i = 0; i < questionIds.length; i++) {
            Answer a = new Answer();
            a.setQuestion(questionRepository.findById(questionIds[i]).get());
            a.setResponse(response);
            a.setValor(answers[i]);
            answerRepository.save(a);
        }

        return "redirect:/survey";
    }

    // DASHBOARD
    @GetMapping("/admin")
    public String admin(Model model) {
        var survey = surveyRepository.findAll().get(0);
        var questions = questionRepository.findBySurveyId(survey.getId());

        model.addAttribute("survey", survey);
        model.addAttribute("questions", questions);

        return "admin";
    }

    // API PARA GRÁFICOS
    @GetMapping("/api/results")
    @ResponseBody
    public Map<Long, Map<String, Object>> results() {
        Map<Long, Map<String, Object>> data = new HashMap<>();

        var answers = answerRepository.findAll();

        for (var a : answers) {
            Long qId = a.getQuestion().getId();
            String tipo = a.getQuestion().getTipo();
            String val = a.getValor();

            data.putIfAbsent(qId, new HashMap<>());
            data.get(qId).put("tipo", tipo);

            Map<String, Long> values =
                    (Map<String, Long>) data.get(qId).getOrDefault("values", new HashMap<>());

            values.put(val, values.getOrDefault(val, 0L) + 1);
            data.get(qId).put("values", values);
        }

        return data;
    }


    @GetMapping("/admin/report")
    public String report(Model model) {
        var survey = surveyRepository.findAll().get(0);
        var answers = answerRepository.findAll();

        model.addAttribute("survey", survey);
        model.addAttribute("answers", answers);

        return "report";
    }

    @GetMapping("/api/last")
    @ResponseBody
    public Long lastUpdate() {
        return answerRepository.count();
    }


}

