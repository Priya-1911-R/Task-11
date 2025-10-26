package com.example.BookFeedback.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.BookFeedback.Model.BookFeedback;
import com.example.BookFeedback.Service.BookFeedbackService;

import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "*")  
@RestController
@RequestMapping("/feedback")
@RequiredArgsConstructor
public class BookFeedbackController {

    private final BookFeedbackService service;

    // POST endpoint to save feedback
    @PostMapping("/add")
    public String addFeedback(@RequestBody BookFeedback feedback) {
        service.saveFeedback(feedback);
        return "Feedback saved!";
    }

    // GET endpoint to get all feedbacks
    @GetMapping("/all")
    public List<BookFeedback> getAllFeedback() {
        return service.getAllFeedbacks();
    }
}
