package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Course;
import java.util.List;

public interface CourseRepository {
    Course findById(Integer id);
    List<Course> findAll();
}