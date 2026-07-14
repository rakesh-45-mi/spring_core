package com.studentmanagement.dto;

import com.studentmanagement.enums.CourseType;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Setter
@ToString
public class CourseDTO {
    private Integer id;
    private String courseName;
    private Double fee;
    private Integer duration;
    private LocalDate courseEnrollmentDate;
    private CourseType type;

}
