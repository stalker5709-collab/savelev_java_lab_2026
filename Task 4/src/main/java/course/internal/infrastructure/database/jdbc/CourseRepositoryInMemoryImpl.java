package course.internal.infrastructure.database.jdbc;

import org.springframework.stereotype.Repository;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@org.springframework.beans.factory.annotation.Qualifier("inMemory")
public class CourseRepositoryInMemoryImpl implements CourseRepository {

    private final List<Course> courses = new ArrayList<>();

    public CourseRepositoryInMemoryImpl() {
        courses.add(new Course(1, "Java для начинающих", "Изучаем основы Java с нуля"));
        courses.add(new Course(2, "Spring Framework", "Разработка приложений на Spring"));
        courses.add(new Course(3, "Базы данных и SQL", "Реляционные базы данных и язык SQL"));
    }

    @Override
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    @Override
    public Optional<Course> findById(Integer id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
}