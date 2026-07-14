package com.studentmanagement.service.Impl;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.exception.CourseNotFoundException;
import com.studentmanagement.model.Course;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.service.CourseService;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CourseServiceImpl implements CourseService {


    @Override
    public CourseDTO findById(Integer courseID) {
        return null;
    }

    @Override
    public List<CourseDTO> findAll() {

        return List.of();
    }
}
