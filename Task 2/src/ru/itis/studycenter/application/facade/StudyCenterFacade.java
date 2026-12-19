package ru.itis.studycenter.application.facade;

import ru.itis.studycenter.application.usecase.AddCourseToPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentPlanUseCase;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.StudyPlan;

import java.util.List;

public class StudyCenterFacade {

    private final AddCourseToPlanUseCase addCourseToPlanUseCase;
    private final GetAllCoursesUseCase getAllCoursesUseCase;
    private final GetStudentPlanUseCase getStudentPlanUseCase;

    public StudyCenterFacade(AddCourseToPlanUseCase addCourseToPlanUseCase,
                             GetAllCoursesUseCase getAllCoursesUseCase,
                             GetStudentPlanUseCase getStudentPlanUseCase) {
        this.addCourseToPlanUseCase = addCourseToPlanUseCase;
        this.getAllCoursesUseCase = getAllCoursesUseCase;
        this.getStudentPlanUseCase = getStudentPlanUseCase;
    }

    public String addCourseToPlan(String studentEmail, Integer courseId) {
        return addCourseToPlanUseCase.execute(studentEmail, courseId);
    }

    public List<Course> getAllCourses() {
        return getAllCoursesUseCase.execute();
    }

    public List<StudyPlan> getStudentPlan(String email) {
        return getStudentPlanUseCase.execute(email);
    }
}