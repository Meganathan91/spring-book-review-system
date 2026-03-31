package com.BookReviewSystem.Entity;

import com.BookReviewSystem.Constant.ConstantEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "book", schema = "own")
public class Book {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    private LocalDate publishedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "genre") //, columnDefinition = "genre_enum"
    private ConstantEnum genre;

    @OneToOne (mappedBy = "book", cascade = CascadeType.ALL)
    private BookDetail bookDetail;

    @OneToMany (mappedBy = "book", cascade = CascadeType.ALL)
    private List<Review> review = new ArrayList<>();

    @ManyToMany (cascade = CascadeType.ALL)
    @JoinTable(
        name = "category_book",
        schema = "own",
        joinColumns = @JoinColumn(name = "book_id"),
        inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Category> categories = new ArrayList<>();

}
