package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.repository.CourseRepository;

import java.util.ArrayList;
import java.util.List;

public class CourseRepositoryInMemory implements CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemory() {
        this.courses.add(new Course(1, "Java для начинающих", "Изучаем основы Java с нуля"));
        this.courses.add(new Course(2, "Spring Framework", "Разработка приложений на Spring"));
        this.courses.add(new Course(3, "Базы данных и SQL", "Реляционные базы данных и язык SQL"));
    }

    @Override
    public Course findById(Integer id) {
        for (Course course : courses) {
            if (course.getId().equals(id)) {
                return course;
            }
        }
        return null;
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }
}