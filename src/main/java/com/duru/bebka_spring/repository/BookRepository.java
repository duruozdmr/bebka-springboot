package com.duru.bebka_spring.repository;

import com.duru.bebka_spring.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
