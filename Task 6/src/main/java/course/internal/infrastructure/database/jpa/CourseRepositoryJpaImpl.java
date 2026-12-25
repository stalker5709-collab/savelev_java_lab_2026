package course.internal.infrastructure.database.jpa;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import java.util.List;

@Repository
public class CourseRepositoryJpaImpl implements CourseRepository {

    private final EntityManager entityManager;

    public CourseRepositoryJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Course> findAll() {
        return entityManager.createQuery(
                        "select c from Course c", Course.class)
                .getResultList();
    }

    @Override
    public Course findById(Integer id) {
        return entityManager.find(Course.class, id);
    }

    @Override
    @Transactional
    public Course save(Course course) {
        return entityManager.merge(course);  // возвращаем managed entity с id
    }
}