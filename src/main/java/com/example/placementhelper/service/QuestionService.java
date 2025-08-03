package com.example.placementhelper.service;

import com.example.placementhelper.dto.QuestionDto;
import com.example.placementhelper.dto.QuestionRequest;
import com.example.placementhelper.dto.UserDto;
import com.example.placementhelper.entity.Question;
import com.example.placementhelper.entity.User;
import com.example.placementhelper.repository.QuestionRepository;
import com.example.placementhelper.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    private final QuestionRepository questionRepo;
    private final UserRepository userRepo;

    // Manual constructor to initialize the final repositories
    public QuestionService(QuestionRepository questionRepo, UserRepository userRepo) {
        this.questionRepo = questionRepo;
        this.userRepo = userRepo;
    }

    public List<QuestionDto> getAllQuestions(User student) {
        return questionRepo.findAll().stream()
                .map(q -> toDto(q, student))
                .collect(Collectors.toList());
    }

    public QuestionDto createQuestion(User student, QuestionRequest req) {
        // Create Question entity without using builder()
        Question question = new Question();
        question.setTitle(req.getTitle());
        question.setDescription(req.getDescription());
        question.setTags(req.getTags());
        question.setStatus("pending");
        question.setStudent(student);

        Question saved = questionRepo.save(question);
        return toDto(saved, student);
    }

    public List<QuestionDto> getPendingQuestions() {
        return questionRepo.findByStatus("pending").stream()
                .map(q -> toDto(q, null))
                .collect(Collectors.toList());
    }

    public Question findById(Long id) {
        return questionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
    }

    private QuestionDto toDto(Question q, User student) {
        QuestionDto dto = new QuestionDto();
        dto.setId(q.getId());
        dto.setTitle(q.getTitle());
        dto.setDescription(q.getDescription());
        dto.setTags(q.getTags());
        dto.setStatus(q.getStatus());

        if (q.getStudent() != null) {
            UserDto userDto = new UserDto();
            userDto.setId(q.getStudent().getId());
            userDto.setName(q.getStudent().getName());
            userDto.setEmail(q.getStudent().getEmail());
            userDto.setRole(q.getStudent().getRole());
            dto.setStudent(userDto);
        } else {
            dto.setStudent(null);
        }

        dto.setMine(student != null && q.getStudent() != null && q.getStudent().getId().equals(student.getId()));

        return dto;
    }

	public UserRepository getUserRepo() {
		return userRepo;
	}
}
