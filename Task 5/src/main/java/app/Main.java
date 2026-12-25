package app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import course.CourseApi;
import course.CreateCourseInfo;
import course.CourseInfo;
import config.ApplicationConfig;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        CourseApi courseApi = context.getBean(CourseApi.class);

        courseApi.createCourse(new CreateCourseInfo("Java для начинающих", "Изучаем основы Java с нуля"));
        courseApi.createCourse(new CreateCourseInfo("Spring Framework", "Разработка приложений на Spring"));

        System.out.println("Все курсы:");
        List<CourseInfo> courses = courseApi.getCourses();
        for (CourseInfo c : courses) {
            System.out.println(c);
        }

        System.out.println("\nКурс по id 1:");
        System.out.println(courseApi.getCourse(1));
    }
}