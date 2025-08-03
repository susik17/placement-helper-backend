package com.example.placementhelper.controller;

import com.example.placementhelper.dto.QuestionDto;
import com.example.placementhelper.dto.QuestionRequest;
import com.example.placementhelper.entity.User;
import com.example.placementhelper.repository.UserRepository;
import com.example.placementhelper.service.QuestionService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "http://localhost:5173")
public class QuestionController {

    private final QuestionService questionService;
    private final UserRepository userRepo;

    // Manual constructor for dependency injection
    public QuestionController(QuestionService questionService, UserRepository userRepo) {
        this.questionService = questionService;
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<QuestionDto> list(@AuthenticationPrincipal UserDetails userDetails) {
        User student = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return questionService.getAllQuestions(student);
    }

    @PostMapping
    public QuestionDto create(@RequestBody QuestionRequest req, @AuthenticationPrincipal UserDetails userDetails) {
        User student = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return questionService.createQuestion(student, req);
    }

    @GetMapping("/pending")
    public List<QuestionDto> pending() {
        return questionService.getPendingQuestions();
    }
  

}
