package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.repository.CourseRepository;

import java.util.List;

public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findById(Integer id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new RuntimeException("Курс с id " + id + " не найден");
        }
        return course;
    }
}