package com.studentmanagement.service.Impl;

import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.exception.StudentNotFoundException;
import com.studentmanagement.model.Student;
import com.studentmanagement.repository.CourseRepository;
import com.studentmanagement.repository.StudentRepository;
import com.studentmanagement.service.CourseService;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private CourseService courseService;

    @Value("${student.not.found}")
    private String studentNotFound;

    @Override
    public void save(StudentDTO studentDTO) {
        Student student=studentMapper.toEntity(studentDTO);
        studentRepository.save(student);
    }

    @Override
    public void  update(int studentId, String courseName) {
        Student student=studentRepository.findStudentWithCourse(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException(studentNotFound);
        }
        studentRepository.update(studentId,courseName);
    }


    @Override
    public StudentDTO findById(int studentId) {
        Student student= studentRepository.findStudent(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException(studentNotFound);
        }
        return studentMapper.toDto(student);
    }

    @Override
    public List<StudentDTO> findAll() {
        List<Student> students = studentRepository.findAll();
        return students.stream()
                .map(studentMapper::toDto)
                .collect(Collectors.toList());

    }

    @Override
    public void deleteByID(int studentId) {
        Student student=studentRepository.findStudent(studentId);
        if(Objects.isNull(student)){
            throw new StudentNotFoundException("not found");
        }
        studentRepository.deleteById(studentId);
    }

}

