package ru.itis.studycenter.config;

import org.h2.tools.Server;
import ru.itis.studycenter.application.facade.StudyCenterFacade;
import ru.itis.studycenter.application.usecase.AddCourseToPlanUseCase;
import ru.itis.studycenter.application.usecase.GetAllCoursesUseCase;
import ru.itis.studycenter.application.usecase.GetStudentPlanUseCase;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudentRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;
import ru.itis.studycenter.infrastructure.repository.db.StudyPlanRepositoryH2;
import ru.itis.studycenter.infrastructure.repository.memory.CourseRepositoryInMemory;
import ru.itis.studycenter.infrastructure.repository.memory.StudentRepositoryInMemory;
import ru.itis.studycenter.infrastructure.repository.memory.StudyPlanRepositoryInMemory;
import ru.itis.studycenter.presentation.console.ConsoleApplication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ApplicationConfig {

    private static final boolean USE_H2 = false;

    public ConsoleApplication build() {
        CourseRepository courseRepository = new CourseRepositoryInMemory();
        StudentRepository studentRepository = new StudentRepositoryInMemory();

        StudyPlanRepository studyPlanRepository;
        if (USE_H2) {
            Connection connection = buildConnection();
            studyPlanRepository = new StudyPlanRepositoryH2(connection, courseRepository);
        } else {
            studyPlanRepository = new StudyPlanRepositoryInMemory();
        }

        StudyCenterFacade studyCenterFacade = new StudyCenterFacade(
                new AddCourseToPlanUseCase(courseRepository, studentRepository, studyPlanRepository),
                new GetAllCoursesUseCase(courseRepository),
                new GetStudentPlanUseCase(studyPlanRepository)
        );

        return new ConsoleApplication(studyCenterFacade);
    }

    private Connection buildConnection() {
        try {
            Server.createWebServer("-webPort", "8082").start();
            Connection connection = DriverManager.getConnection("jdbc:h2:~/study_center", "sa", "");

            try (var statement = connection.createStatement()) {
                statement.execute("""
                    CREATE TABLE IF NOT EXISTS study_plan (
                        student_email VARCHAR(255) NOT NULL,
                        course_id INTEGER NOT NULL,
                        created_at TIMESTAMP NOT NULL,
                        PRIMARY KEY (student_email, course_id)
                    )
                    """);
            }

            return connection;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}