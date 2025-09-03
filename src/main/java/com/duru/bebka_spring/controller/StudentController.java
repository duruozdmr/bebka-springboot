package com.duru.bebka_spring.controller;


import com.duru.bebka_spring.model.Student;
import com.duru.bebka_spring.service.StudentService;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@Data
@AllArgsConstructor
@RequestMapping("/students")

public class StudentController {
    private final StudentService studentService;

    @PostMapping( "/addStudent")
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    //@GetMapping("/search")
    //public List <Student> findAll(Pageable pageable){
      //  return studentService.findAll(pageable);
    //}

}
