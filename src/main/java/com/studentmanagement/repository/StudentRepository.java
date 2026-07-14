package com.studentmanagement.repository;

import com.studentmanagement.model.Student;

import java.util.List;

public interface StudentRepository {
    void save(Student student);

    void update(int studentId, String courseName);

    List<Student> findAll();


    Student findStudent(int studentId);

    Student findStudentWithCourse(int studentId);

    void deleteById(int studentId);
}
