package com.duru.bebka_spring.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "books")
@Data
@NoArgsConstructor
@AllArgsConstructor


public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long bookId;
    private String bookName;
    private String author;
    private String year;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id")
    @JsonBackReference //dto kullanılmadığında sonsuz döngüyü engelliyormuş
    private Student student;
}
