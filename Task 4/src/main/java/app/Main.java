package app;

import course.CourseApi;
import course.CourseInfo;
import config.ApplicationConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);

        CourseApi courseApi = context.getBean(CourseApi.class);

        System.out.println("Все курсы:");
        List<CourseInfo> courses = courseApi.getCourses();
        for (CourseInfo c : courses) {
            System.out.println(c);
        }

        System.out.println("\nКурс по id 1:");
        CourseInfo course = courseApi.getCourse(1);
        System.out.println(course);

        System.out.println("\nКурс по id 99 (должна быть ошибка):");
        try {
            courseApi.getCourse(99);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}