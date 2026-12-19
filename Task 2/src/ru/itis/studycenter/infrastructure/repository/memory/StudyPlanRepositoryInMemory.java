package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryInMemory implements StudyPlanRepository {

    private final List<StudyPlan> plans = new ArrayList<>();

    @Override
    public void save(StudyPlan plan) {
        if (plan != null) {
            plans.add(plan);
        } else {
            throw new RuntimeException("Plan cannot be null");
        }
    }

    @Override
    public List<StudyPlan> findAllByStudent_Email(String email) {
        List<StudyPlan> result = new ArrayList<>();
        for (StudyPlan plan : plans) {
            if (plan.getStudent() != null && plan.getStudent().getEmail().equals(email)) {
                result.add(plan);
            }
        }
        return result;
    }

    @Override
    public boolean contains(String studentEmail, Integer courseId) {
        for (StudyPlan plan : plans) {
            if (plan.getStudent() != null && plan.getStudent().getEmail().equals(studentEmail)) {
                if (plan.hasCourse(courseId)) {
                    return true;
                }
            }
        }
        return false;
    }
}