package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.entities.StudyPlan;
import ru.itis.studycenter.repository.CourseRepository;
import ru.itis.studycenter.repository.StudentRepository;
import ru.itis.studycenter.repository.StudyPlanRepository;

import java.util.List;

public class AddCourse {

    private final CourseService courseService;
    private final StudentService studentService;
    private final StudyPlanService studyPlanService;

    public AddCourse(CourseRepository courseRepository,
                     StudentRepository studentRepository,
                     StudyPlanRepository studyPlanRepository) {
        this.courseService = new CourseService(courseRepository);
        this.studentService = new StudentService(studentRepository);
        this.studyPlanService = new StudyPlanService(studyPlanRepository);
    }

    public String addCourseToPlan(String studentEmail, Integer courseId) {
        Student student = studentService.findByEmail(studentEmail);
        Course course = courseService.findById(courseId);

        if (studyPlanService.contains(studentEmail, courseId)) {
            return "Курс \"" + course.getTitle() + "\" уже есть в плане обучения студента " + studentEmail + ".";
        }

        StudyPlan plan = new StudyPlan();
        plan.setStudent(student);
        plan.addCourse(course);
        studyPlanService.save(plan);

        return "Курс \"" + course.getTitle() + "\" успешно добавлен в план обучения студента " + studentEmail + ".";
    }

    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    public List<StudyPlan> getPlansByStudent(String email) {
        return studyPlanService.findAllByStudent_Email(email);
    }
}