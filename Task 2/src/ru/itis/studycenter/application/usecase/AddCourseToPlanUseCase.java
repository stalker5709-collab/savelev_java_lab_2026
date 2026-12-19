package ru.itis.studycenter.application.usecase;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

public class AddCourseToPlanUseCase {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final StudyPlanRepository studyPlanRepository;

    public AddCourseToPlanUseCase(CourseRepository courseRepository,
                                  StudentRepository studentRepository,
                                  StudyPlanRepository studyPlanRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.studyPlanRepository = studyPlanRepository;
    }

    public String execute(String studentEmail, Integer courseId) {
        Student student = studentRepository.findByEmail(studentEmail);
        if (student == null) {
            throw new RuntimeException("Студент с email " + studentEmail + " не найден");
        }

        Course course = courseRepository.findById(courseId);
        if (course == null) {
            throw new RuntimeException("Курс с id " + courseId + " не найден");
        }

        if (studyPlanRepository.contains(studentEmail, courseId)) {
            return "Курс \"" + course.getTitle() + "\" уже есть в плане обучения студента " + studentEmail + ".";
        }

        StudyPlan plan = new StudyPlan();
        plan.setStudent(student);
        plan.addCourse(course);
        studyPlanRepository.save(plan);

        return "Курс \"" + course.getTitle() + "\" успешно добавлен в план обучения студента " + studentEmail + ".";
    }
}