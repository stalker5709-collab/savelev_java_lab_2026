package app;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import course.CourseApi;
import config.ApplicationConfig;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        CourseApi courseApi = context.getBean(CourseApi.class);

        System.out.println("Все курсы:");
        System.out.println(courseApi.getCourses());

        System.out.println("\nКурс по id 1:");
        System.out.println(courseApi.getCourse(1));

        System.out.println("\nКурс по id 99 (должна быть ошибка):");
        try {
            System.out.println(courseApi.getCourse(99));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}