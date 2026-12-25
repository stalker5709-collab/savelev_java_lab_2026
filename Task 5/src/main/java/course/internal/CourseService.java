package course.internal;

import org.springframework.stereotype.Component;
import course.CourseApi;
import course.CreateCourseInfo;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;

import java.util.List;

@Component
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream().map(
                        course -> new CourseInfo(course.getId(), course.getTitle(), course.getDescription()))
                .toList();
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new IllegalArgumentException("Курс с таким id не найден");
        }
        return new CourseInfo(course.getId(), course.getTitle(), course.getDescription());
    }

    @Override
    public void createCourse(CreateCourseInfo info) {
        Course newCourse = new Course(
                info.getTitle(),
                info.getDescription()
        );
        courseRepository.save(newCourse);
    }
}