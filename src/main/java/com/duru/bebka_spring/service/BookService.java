package com.duru.bebka_spring.service;


import com.duru.bebka_spring.model.Book;
import com.duru.bebka_spring.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public Book addBook(Book book)
    {
        return bookRepository.save(book);
    }


}


