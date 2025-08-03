package com.example.placementhelper.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.placementhelper.dto.AnswerDto;
import com.example.placementhelper.dto.AnswerRequest;
import com.example.placementhelper.dto.QuestionDto;
import com.example.placementhelper.dto.UserDto;
import com.example.placementhelper.entity.Answer;
import com.example.placementhelper.entity.Question;
import com.example.placementhelper.entity.User;
import com.example.placementhelper.repository.AnswerRepository;
import com.example.placementhelper.repository.QuestionRepository;
import com.example.placementhelper.repository.UserRepository;

@Service
public class AnswerService {

    private final AnswerRepository answerRepo;
    private final QuestionRepository questionRepo;
    private final UserRepository userRepo;

    // Manual constructor for dependency injection
    public AnswerService(AnswerRepository answerRepo, QuestionRepository questionRepo, UserRepository userRepo) {
        this.answerRepo = answerRepo;
        this.questionRepo = questionRepo;
        this.userRepo = userRepo;
    }

    public AnswerDto createAnswer(User senior, Long questionId, AnswerRequest req) {
        Question question = questionRepo.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        // Create Answer entity without builder()
        Answer answer = new Answer();
        answer.setContent(req.getContent());
        answer.setQuestion(question);
        answer.setSenior(senior);

        // Update question status to answered
        question.setStatus("answered");
        questionRepo.save(question);

        Answer saved = answerRepo.save(answer);
        
        return toDto(saved);
    }

    public List<AnswerDto> getAnswersBySenior(User senior) {
        return answerRepo.findBySeniorId(senior.getId())
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<AnswerDto> getAnswersForQuestion(Long questionId) {
        return answerRepo.findByQuestionId(questionId)
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private AnswerDto toDto(Answer answer) {
        AnswerDto dto = new AnswerDto();
        dto.setId(answer.getId());
        dto.setContent(answer.getContent());

        if (answer.getQuestion() != null) {
            Question q = answer.getQuestion();
            QuestionDto questionDto = new QuestionDto();
            questionDto.setId(q.getId());
            questionDto.setTitle(q.getTitle());
            dto.setQuestion(questionDto);
        } else {
            dto.setQuestion(null);
        }

        if (answer.getSenior() != null) {
            User s = answer.getSenior();
            UserDto seniorDto = new UserDto();
            seniorDto.setId(s.getId());
            seniorDto.setName(s.getName());
            seniorDto.setEmail(s.getEmail());
            seniorDto.setRole(s.getRole());
            dto.setSenior(seniorDto);
        } else {
            dto.setSenior(null);
        }

        return dto;
    }

	public UserRepository getUserRepo() {
		return userRepo;
	}
}
