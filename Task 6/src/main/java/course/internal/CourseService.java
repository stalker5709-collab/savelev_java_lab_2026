package course.internal;

import org.springframework.stereotype.Component;
import course.CourseApi;
import course.CreateCourseInfo;
import course.CourseInfo;
import course.internal.domain.Course;
import course.internal.domain.CourseRepository;
import course.internal.domain.Lesson;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class CourseService implements CourseApi {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<CourseInfo> getCourses() {
        return courseRepository.findAll().stream().map(
                        course -> new CourseInfo(
                                course.getId(),
                                course.getTitle(),
                                course.getDescription(),
                                course.getLessons().stream()
                                        .map(Lesson::getTitle)
                                        .collect(Collectors.toList())
                        ))
                .toList();
    }

    @Override
    public CourseInfo getCourse(Integer id) {
        Course course = courseRepository.findById(id);

        if (course == null) {
            throw new IllegalArgumentException("Курс с таким id не найден");
        }
        return new CourseInfo(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getLessons().stream()
                        .map(Lesson::getTitle)
                        .collect(Collectors.toList())
        );
    }

    @Override
    public void createCourse(CreateCourseInfo info) {
        Course newCourse = new Course(info.getTitle(), info.getDescription());
        Course savedCourse = courseRepository.save(newCourse);  // теперь возвращает курс с id

        Set<Lesson> lessons = info.getLessonTitles().stream()
                .map(title -> new Lesson(title, savedCourse))
                .collect(Collectors.toSet());

        savedCourse.setLessons(lessons);
        courseRepository.save(savedCourse);
    }
}