package com.example.placementhelper.repository;

import com.example.placementhelper.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByStudentId(Long studentId);
    List<Question> findByStatus(String status);
}
