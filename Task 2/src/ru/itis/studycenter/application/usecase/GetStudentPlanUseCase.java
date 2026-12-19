package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.util.List;

public class GetStudentPlanUseCase {

    private final StudyPlanRepository studyPlanRepository;

    public GetStudentPlanUseCase(StudyPlanRepository studyPlanRepository) {
        this.studyPlanRepository = studyPlanRepository;
    }

    public List<StudyPlan> execute(String email) {
        return studyPlanRepository.findAllByStudent_Email(email);
    }
}