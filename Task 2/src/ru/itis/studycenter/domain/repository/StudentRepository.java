package ru.itis.studycenter.domain.repository;

import ru.itis.studycenter.domain.model.Student;

public interface StudentRepository {
    Student findByEmail(String email);
}