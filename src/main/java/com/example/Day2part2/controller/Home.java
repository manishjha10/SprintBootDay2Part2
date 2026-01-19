package com.example.Day2part2.controller;
import java.util.*;
import com.example.Day2part2.model.StudentModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {

    //    @GetMapping("/")
//    public StudentModel getStudent() {
//        StudentModel student = new StudentModel(1, "MJ", "mj@gmail.com");
//        return student;
//    }
    @GetMapping("/")
    public List<StudentModel> getStudents() {
        List<StudentModel> students = new ArrayList<>();

        students.add(new StudentModel(1, "MJ", "mj@gmail.com"));
        students.add(new StudentModel(2, "Amit", "amit@gmail.com"));
        students.add(new StudentModel(3, "Ravi", "ravi@gmail.com"));
        students.add(new StudentModel(4, "Neha", "neha@gmail.com"));
        students.add(new StudentModel(5, "Pooja", "pooja@gmail.com"));

        return students;

    }
}
