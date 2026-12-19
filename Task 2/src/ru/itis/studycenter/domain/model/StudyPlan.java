package ru.itis.studycenter.domain.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StudyPlan {

    private final LocalDate createdAt;
    private Student student;
    private final List<Course> courses;

    public StudyPlan() {
        this.createdAt = LocalDate.now();
        this.courses = new ArrayList<>();
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        if (student == null) {
            throw new RuntimeException("Student cannot be null");
        }
        this.student = student;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (course == null) {
            throw new RuntimeException("Course cannot be null");
        }
        courses.add(course);
    }

    public boolean hasCourse(Integer courseId) {
        for (Course course : courses) {
            if (course.getId().equals(courseId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        if (courses.isEmpty()) {
            return "StudyPlan{createdAt=" + createdAt +
                    ", studentEmail=" + (student != null ? student.getEmail() : "null") +
                    ", courses=[]}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("StudyPlan{createdAt=").append(createdAt);
        sb.append(", studentEmail=").append(student != null ? student.getEmail() : "null");
        sb.append(", courses=[");
        for (Course c : courses) {
            sb.append(c.getTitle()).append("; ");
        }
        sb.append("]}");
        return sb.toString();
    }
}