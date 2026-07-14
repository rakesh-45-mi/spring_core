package com.studentmanagement.repository.Impl;

import com.studentmanagement.model.Course;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.CourseRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseRepositoryImpl implements CourseRepository {

    private SessionFactory sessionFactory;
    @Override
    public Course findById(Integer id) {
        return null;
    }

    @Override
    public List<Course> findAll() {
        return List.of();
    }


}
