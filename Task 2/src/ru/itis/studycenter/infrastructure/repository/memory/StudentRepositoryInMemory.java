package ru.itis.studycenter.infrastructure.repository.memory;

import ru.itis.studycenter.domain.model.Student;
import ru.itis.studycenter.domain.repository.StudentRepository;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemory implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemory() {
        students.add(new Student(1, "ivan@example.com", "Иван Иванов"));
        students.add(new Student(2, "marina@example.com", "Марина Петрова"));
    }

    @Override
    public Student findByEmail(String email) {
        for (Student student : students) {
            if (student.getEmail().equals(email)) {
                return student;
            }
        }
        return null;
    }
}