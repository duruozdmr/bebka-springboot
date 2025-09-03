package com.duru.bebka_spring.repository;

import com.duru.bebka_spring.model.Student;
import org.hibernate.query.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
   // Page <Student> findAll(Pageable pageable);
   //Page<Student> findByNameContaining(String name, Pageable pageable);
}
