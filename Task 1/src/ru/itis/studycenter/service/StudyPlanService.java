package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.StudyPlan;
import ru.itis.studycenter.repository.StudyPlanRepository;

import java.util.List;

public class StudyPlanService {

    private final StudyPlanRepository studyPlanRepository;

    public StudyPlanService(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public void save(StudyPlan plan) {
        studyPlanRepository.save(plan);
    }

    public List<StudyPlan> findAllByStudent_Email(String email) {
        return studyPlanRepository.findAllByStudent_Email(email);
    }

    public boolean contains(String studentEmail, Integer courseId) {
        return studyPlanRepository.contains(studentEmail, courseId);
    }
}