package com.example.mongo_spring_final.service;

import com.example.mongo_spring_final.entity.Feedback;
import com.example.mongo_spring_final.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {
    @Autowired
    private final FeedbackRepository feedbackRepo;

    public FeedbackService(FeedbackRepository feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    public List<Feedback> getFeedbacksByCustomer(String customerId) {
        return feedbackRepo.findByCustomerId(customerId);
    }

    public Feedback createFeedback(Feedback f) {
        return feedbackRepo.save(f);
    }
}
