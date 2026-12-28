package com.example.mockinterview;

import jakarta.persistence.*;

@Entity
public class Attempt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(columnDefinition = "TEXT")
    public String question;

    @Column(columnDefinition = "TEXT")
    public String answer;

    @Column(columnDefinition = "TEXT")
    public String feedback;
}