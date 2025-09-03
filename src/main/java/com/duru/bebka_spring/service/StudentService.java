package com.duru.bebka_spring.service;


import com.duru.bebka_spring.model.Student;
import com.duru.bebka_spring.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.print.Pageable;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    //public List <Student> findAll(Pageable pageable){
        //return studentRepository.findAll(pageable);
    //}
}
