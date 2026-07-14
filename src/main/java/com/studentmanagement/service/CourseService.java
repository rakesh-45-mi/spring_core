package com.studentmanagement.service;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.model.Student;

import java.util.List;

public interface CourseService {

    CourseDTO findById(Integer courseID);

    List<CourseDTO> findAll();

}