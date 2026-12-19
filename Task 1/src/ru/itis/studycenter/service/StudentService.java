package ru.itis.studycenter.service;

import ru.itis.studycenter.entities.Student;
import ru.itis.studycenter.repository.StudentRepository;

public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student findByEmail(String email) {
        if (email == null) {
            throw new RuntimeException("Email не может быть null");
        }
        Student student = studentRepository.findByEmail(email);
        if (student == null) {
            throw new RuntimeException("Студент с email " + email + " не найден");
        }
        return student;
    }
}