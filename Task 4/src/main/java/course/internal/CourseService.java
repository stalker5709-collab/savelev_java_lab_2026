package course.internal;

import course.CourseApi;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import course.notifier.EnrollmentNotifier;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;
    private final Optional<EnrollmentNotifier> notifier;

    public CourseService(@Qualifier("inMemory") CourseRepository courseRepository,
                         Optional<EnrollmentNotifier> notifier) {
        this.courseRepository = courseRepository;
        this.notifier = notifier;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream()
                .map(c -> new CourseInfo(c.getId(), c.getTitle(), c.getDescription()))
                .toList();
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Курс с id " + id + " не найден"));

        notifier.ifPresent(n -> n.notify("student@example.com", course.getTitle()));

        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription());
    }
}