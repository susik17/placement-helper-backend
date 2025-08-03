package com.example.placementhelper.repository;

import com.example.placementhelper.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    List<Answer> findBySeniorId(Long seniorId);
    List<Answer> findByQuestionId(Long questionId);
}
