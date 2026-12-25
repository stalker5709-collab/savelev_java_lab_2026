package course.internal.domain;

import java.util.List;

public interface CourseRepository {
    List<Course> findAll();
    Course findById(Integer id);
    void save(Course course);
}