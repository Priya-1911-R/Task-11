package com.example.BookFeedback.Repositery;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.BookFeedback.Model.BookFeedback;

public interface BookFeedbackRepository extends JpaRepository<BookFeedback, Long> {
}
