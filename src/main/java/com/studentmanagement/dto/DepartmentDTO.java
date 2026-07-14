package com.studentmanagement.dto;

import com.studentmanagement.enums.Specialization;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class DepartmentDTO {
    private Integer id;
    private Specialization name;
}
