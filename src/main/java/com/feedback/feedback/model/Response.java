package com.feedback.feedback.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Response {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String tokenSesion;

    private LocalDateTime fecha = LocalDateTime.now();

    @ManyToOne
    private Survey survey;
}
