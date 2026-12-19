package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.Course;

import java.util.List;

public interface CourseRepository {
    Course findById(Integer id);
    List<Course> findAll();
}