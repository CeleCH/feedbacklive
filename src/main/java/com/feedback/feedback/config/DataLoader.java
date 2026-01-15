package com.feedback.feedback.config;

import com.feedback.feedback.model.Question;
import com.feedback.feedback.model.Survey;
import com.feedback.feedback.repository.QuestionRepository;
import com.feedback.feedback.repository.SurveyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initData(SurveyRepository surveyRepository, QuestionRepository questionRepository) {
        return args -> {

            if (surveyRepository.count() == 0) {
                Survey survey = new Survey();
                survey.setTitulo("Encuesta de Satisfacción");
                survey.setDescripcion("Cuéntanos qué te pareció el servicio");
                survey.setActiva(true);

                surveyRepository.save(survey);

                Question q1 = new Question();
                q1.setTexto("¿Cómo calificarías el servicio?");
                q1.setTipo("ESCALA");
                q1.setSurvey(survey);

                Question q2 = new Question();
                q2.setTexto("¿Qué podemos mejorar?");
                q2.setTipo("TEXTO");
                q2.setSurvey(survey);

                questionRepository.save(q1);
                questionRepository.save(q2);
            }
        };
    }
}
