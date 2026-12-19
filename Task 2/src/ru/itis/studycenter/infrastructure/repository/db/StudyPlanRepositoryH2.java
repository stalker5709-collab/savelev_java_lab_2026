package ru.itis.studycenter.infrastructure.repository.db;

import ru.itis.studycenter.domain.model.Course;
import ru.itis.studycenter.domain.model.StudyPlan;
import ru.itis.studycenter.domain.repository.CourseRepository;
import ru.itis.studycenter.domain.repository.StudyPlanRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudyPlanRepositoryH2 implements StudyPlanRepository {

    private static final String SQL_INSERT = "insert into study_plan (student_email, course_id, created_at) values (?, ?, ?)";
    private static final String SQL_SELECT = "select course_id from study_plan where student_email = ?";

    private final Connection connection;
    private final CourseRepository courseRepository;

    public StudyPlanRepositoryH2(Connection connection, CourseRepository courseRepository) {
        this.connection = connection;
        this.courseRepository = courseRepository;
    }

    @Override
    public void save(StudyPlan plan) {
        if (plan == null) {
            throw new RuntimeException("Plan cannot be null");
        }
        try (PreparedStatement statement = connection.prepareStatement(SQL_INSERT)) {
            for (Course course : plan.getCourses()) {
                statement.setString(1, plan.getStudent().getEmail());
                statement.setInt(2, course.getId());
                statement.setTimestamp(3, new java.sql.Timestamp(System.currentTimeMillis()));
                statement.executeUpdate();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<StudyPlan> findAllByStudent_Email(String email) {
        List<StudyPlan> plans = new ArrayList<>();
        StudyPlan plan = new StudyPlan();
        try (PreparedStatement statement = connection.prepareStatement(SQL_SELECT)) {
            statement.setString(1, email);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    Integer courseId = resultSet.getInt("course_id");
                    Course course = courseRepository.findById(courseId);
                    if (course != null) {
                        plan.addCourse(course);
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        if (!plan.getCourses().isEmpty()) {
            plans.add(plan);
        }
        return plans;
    }

    @Override
    public boolean contains(String studentEmail, Integer courseId) {
        String sql = "select 1 from study_plan where student_email = ? and course_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, studentEmail);
            statement.setInt(2, courseId);
            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}