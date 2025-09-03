package com.duru.bebka_spring.repository;

import com.duru.bebka_spring.model.Book;
import com.duru.bebka_spring.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long > {}
