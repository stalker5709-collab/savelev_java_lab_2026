package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.StudyPlan;

import java.util.List;

public interface StudyPlanRepository {
    void save(StudyPlan plan);
    List<StudyPlan> findAllByStudent_Email(String email);
    boolean contains(String studentEmail, Integer courseId);
}