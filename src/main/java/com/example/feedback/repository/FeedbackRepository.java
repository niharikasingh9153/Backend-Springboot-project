package com.example.feedback.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.feedback.model.Feedback;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}
