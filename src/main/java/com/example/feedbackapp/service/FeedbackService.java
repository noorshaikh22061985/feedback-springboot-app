package com.example.feedbackapp.service;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.example.feedbackapp.model.Feedback;
import com.example.feedbackapp.repository.FeedbackRepository;

@Service
public class FeedbackService {
    private final FeedbackRepository repo;
    LockMode lm = LockMode.PESSIMISTIC_WRITE;
    

    public FeedbackService(FeedbackRepository repo) {
        this.repo = repo;
    }

    public Feedback save(Feedback feedback) {
        return repo.save(feedback);
    }

    public List<Feedback> findAll() {
        return repo.findAll();
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }
}
