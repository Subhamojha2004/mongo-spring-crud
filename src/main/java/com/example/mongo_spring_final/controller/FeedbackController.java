package com.example.mongo_spring_final.controller;

import com.example.mongo_spring_final.entity.Feedback;
import com.example.mongo_spring_final.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedbacks")
public class FeedbackController {
    @Autowired
    private  FeedbackService service;


    @GetMapping("/customer/{customerId}")
    public List<Feedback> getFeedbacks(@PathVariable String customerId) {
        return service.getFeedbacksByCustomer(customerId);
    }

    @PostMapping
    public Feedback create(@RequestBody Feedback feedback) {
        return service.createFeedback(feedback);
    }
}
