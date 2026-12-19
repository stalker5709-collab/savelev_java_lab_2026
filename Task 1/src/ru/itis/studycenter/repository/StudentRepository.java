package ru.itis.studycenter.repository;

import ru.itis.studycenter.entities.Student;
import java.util.List;

public interface StudentRepository {
    Student findByEmail(String email);
    List<Student> findAll();
}