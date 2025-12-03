package com.example.mongo_spring_final.entity;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
@Data
@Document(collection = "feedbacks")
public class Feedback {

    @Id
    private String id;
    private String customerId;
    private int rating;     // 1–5
    private String comment;
    private LocalDate date;

    public Feedback() {
        this.date = LocalDate.now();
    }

    public Feedback(String customerId, int rating, String comment) {
        this.customerId = customerId;
        this.rating = rating;
        this.comment = comment;
        this.date = LocalDate.now();
    }

    // getters and setters
}