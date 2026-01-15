package com.feedback.feedback.repository;

import com.feedback.feedback.model.Response;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResponseRepository extends JpaRepository<Response, Long> {
}
