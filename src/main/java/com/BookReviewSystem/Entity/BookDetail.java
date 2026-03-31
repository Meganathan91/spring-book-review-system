package com.BookReviewSystem.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table (name = "book_detail", schema = "own")
public class BookDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String isbn;
    private Integer pageCount;
    private String publisher;

    @OneToOne (cascade = CascadeType.ALL)
    @JoinColumn ( name = "book_id" )
    private Book book;
}