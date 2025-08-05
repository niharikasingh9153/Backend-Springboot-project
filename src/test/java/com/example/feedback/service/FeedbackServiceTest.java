package com.example.feedback.service;

import com.example.feedback.model.Feedback;
import com.example.feedback.repository.FeedbackRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class FeedbackServiceTest {

    @Test
    void testSaveFeedback() {
        FeedbackRepository mockRepo = mock(FeedbackRepository.class);
        FeedbackService service = new FeedbackService(mockRepo);

        Feedback feedback = new Feedback();
        feedback.setName("Niharika");
        feedback.setEmail("niharika@example.com");
        feedback.setMessage("This is my first feedback!");
        feedback.setCreatedAt(LocalDateTime.now());

        when(mockRepo.save(feedback)).thenReturn(feedback);

        Feedback saved = service.saveFeedback(feedback);

        assertEquals("Niharika", saved.getName());
        assertEquals("niharika@example.com", saved.getEmail());
        verify(mockRepo, times(1)).save(feedback);
    }
}
