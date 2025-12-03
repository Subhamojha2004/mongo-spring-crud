package com.example.mongo_spring_final.repository;

import com.example.mongo_spring_final.entity.Feedback;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FeedbackRepository extends MongoRepository<Feedback, String> {
    List<Feedback> findByCustomerId(String customerId);
}
