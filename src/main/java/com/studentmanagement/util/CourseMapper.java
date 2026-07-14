package com.studentmanagement.util;

import com.studentmanagement.dto.CourseDTO;
import com.studentmanagement.model.Course;


public interface CourseMapper {

    Course toEntity(CourseDTO courseDTO);

    CourseDTO toDto(Course course);

}
