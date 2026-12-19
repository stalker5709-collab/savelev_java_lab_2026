package ru.itis.studycenter.presentation.console;

import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.StudyPlan;

import java.util.List;
import java.util.Scanner;

public class ConsoleApplication {

    private final StudyCenterFacade studyCenterFacade;

    public ConsoleApplication(StudyCenterFacade studyCenterFacade) {
        this.studyCenterFacade = studyCenterFacade;
    }

    public void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите email студента:");
        String email = scanner.nextLine();

        while (true) {
            System.out.println("\nСписок курсов:");
            List<Course> courses = studyCenterFacade.getAllCourses();
            if (courses.isEmpty()) {
                System.out.println("Курсов нет.");
            } else {
                for (Course course : courses) {
                    System.out.println(course);
                }
            }

            System.out.println("Введите id курса для добавления в план (0 для выхода):");
            String input = scanner.nextLine();
            if ("0".equals(input)) {
                break;
            }

            try {
                Integer courseId = Integer.parseInt(input);
                String result = studyCenterFacade.addCourseToPlan(email, courseId);
                System.out.println(result);

                System.out.println("\nВаш план обучения:");
                List<StudyPlan> plans = studyCenterFacade.getStudentPlan(email);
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