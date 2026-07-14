package com.studentmanagement;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.dto.StudentDTO;
import com.studentmanagement.service.StudentService;
import com.studentmanagement.util.InputUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import java.util.List;
import java.util.Scanner;

@RequiredArgsConstructor
public class App {
    private final StudentService studentService;
   public static void main(String[] args) {
        try(AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class)){
            App app = new App(context.getBean(StudentService.class));
            app.run();
        }
    }
    public void run(){
        try(Scanner sc = new Scanner(System.in)){
            do{
                int choice = InputUtil.acceptMenuOption(sc);
                switch (choice){
                    case 1:
                        StudentDTO studentDTO=InputUtil.acceptStudentDetailsToSave(sc);
                        studentService.save(studentDTO);
                        System.out.println("Student Details Saved Successfully");
                        break;
                    case 2:
                        int studentId= InputUtil.acceptStudentIdToOperate(sc);
                        StudentDTO studentDTO1 =studentService.findById(studentId);
                        System.out.println(studentDTO1);
                        break;
                    case 3:
                        studentId =InputUtil.acceptStudentIdToOperate(sc);
                        String courseName = InputUtil.acceptCourseDetailsToUpdate(sc);
                        studentService.update(studentId,courseName);
                        System.out.println("Course Details Updated Successfully");
                        break;
                    case 4:
                        studentId = InputUtil.acceptStudentIdToOperate(sc);
                        studentService.deleteByID(studentId);
                        System.out.println("Student Detail Deleted Successfully !!!");
                        break;
                    case 5:
                        List<StudentDTO> allStudents = studentService.findAll();
                        if(allStudents.isEmpty()){
                            System.out.println("No students found.");
                        } else {
                            allStudents.forEach(System.out::println);
                        }
                        break;
                    default:
                        System.out.println("Invalid Option");
                }

            }while (InputUtil.wantToContinue(sc));
        }
    }
}
