package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.StudyPlan;
import java.util.List;

public interface StudyPlanRepository {
    void save(StudyPlan plan);
    List<StudyPlan> findAllByStudent_Email(String email);
    boolean contains(String studentEmail, Integer courseId);
}