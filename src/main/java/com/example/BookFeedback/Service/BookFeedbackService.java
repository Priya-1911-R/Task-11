package com.example.BookFeedback.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.BookFeedback.Model.BookFeedback;
import com.example.BookFeedback.Repositery.BookFeedbackRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookFeedbackService {

    private final BookFeedbackRepository repository;

    public BookFeedback saveFeedback(BookFeedback feedback) {
        return repository.save(feedback);
    }

    public List<BookFeedback> getAllFeedbacks() {
        return repository.findAll();
    }
}
