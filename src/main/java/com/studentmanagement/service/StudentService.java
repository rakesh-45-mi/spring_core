package com.studentmanagement.service;

import com.studentmanagement.dto.StudentDTO;

import java.util.List;

public interface StudentService {
    void save(StudentDTO studentDTO);

    void update(int studentId, String courseName);

    StudentDTO findById(int studentId);

    List<StudentDTO> findAll();

    void deleteByID(int studentId);
}
