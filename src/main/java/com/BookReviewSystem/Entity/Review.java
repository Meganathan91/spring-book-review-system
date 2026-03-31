package com.BookReviewSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "review", schema = "own")
public class Review {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer rating;

    private String comment;

    private String reviewerName;

    @ManyToOne (cascade = CascadeType.ALL)
    @JoinColumn(name = "book_id")
    private Book book;
}
