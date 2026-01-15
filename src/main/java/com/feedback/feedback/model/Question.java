package com.feedback.feedback.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String texto;

    private String tipo; // OPCION, ESCALA, TEXTO

    @ManyToOne
    private Survey survey;
}
