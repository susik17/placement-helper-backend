package com.example.placementhelper.controller;

import com.example.placementhelper.dto.AnswerDto;
import com.example.placementhelper.dto.AnswerRequest;
import com.example.placementhelper.entity.User;
import com.example.placementhelper.repository.UserRepository;
import com.example.placementhelper.service.AnswerService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
@CrossOrigin(origins = "http://localhost:5173")
public class AnswerController {

    private final AnswerService answerService;
    private final UserRepository userRepo;

    // Manual constructor for dependency injection
    public AnswerController(AnswerService answerService, UserRepository userRepo) {
        this.answerService = answerService;
        this.userRepo = userRepo;
    }

    @PostMapping("/question/{questionId}")
    public AnswerDto answerQuestion(
            @PathVariable Long questionId,
            @RequestBody AnswerRequest req,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        User senior = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return answerService.createAnswer(senior, questionId, req);
    }

    @GetMapping("/my-answers")
    public List<AnswerDto> myAnswers(@AuthenticationPrincipal UserDetails userDetails) {
        User senior = userRepo.findByEmail(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        return answerService.getAnswersBySenior(senior);
    }

    @GetMapping("/question/{questionId}")
    public List<AnswerDto> answersForQuestion(@PathVariable Long questionId) {
        return answerService.getAnswersForQuestion(questionId);
    }
}
