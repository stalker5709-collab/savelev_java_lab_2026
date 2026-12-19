package ru.itis.studycenter.view;

import ru.itis.studycenter.entities.Course;
import ru.itis.studycenter.entities.StudyPlan;
import ru.itis.studycenter.repository.CourseRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudentRepositoryInMemoryImpl;
import ru.itis.studycenter.repository.StudyPlanRepositoryInMemoryImpl;
import ru.itis.studycenter.service.AddCourse;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final AddCourse useCase;

    public ConsoleView() {
        this.useCase = new AddCourse(
                new CourseRepositoryInMemoryImpl(),
                new StudentRepositoryInMemoryImpl(),
                new StudyPlanRepositoryInMemoryImpl()
        );
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите email студента:");
        String email = scanner.nextLine();

        while (true) {
            System.out.println("\nСписок курсов:");
            List<Course> courses = useCase.getAllCourses();
            if (courses.isEmpty()) {
                System.out.println("Курсов нет.");
            } else {
                for (Course c : courses) {
                    System.out.println(c);
                }
            }

            System.out.println("Введите id курса для добавления в план (0 для выхода):");
            String input = scanner.nextLine();
            if ("0".equals(input)) {
                break;
            }

            try {
                Integer courseId = Integer.parseInt(input);
                String result = useCase.addCourseToPlan(email, courseId);
                System.out.println(result);

                System.out.println("\nВаш план обучения:");
                List<StudyPlan> plans = useCase.getPlansByStudent(email);
                for (StudyPlan plan : plans) {
                    System.out.println(plan);
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректный числовой id.");
            } catch (RuntimeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }

        System.out.println("До свидания!");
    }
}