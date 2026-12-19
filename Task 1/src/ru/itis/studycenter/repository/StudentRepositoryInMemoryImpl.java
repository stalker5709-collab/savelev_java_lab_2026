package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryInMemoryImpl implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public StudentRepositoryInMemoryImpl() {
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

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }
}