package com.BookReviewSystem.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "category", schema = "own")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Book category must not empty")
    private String name;

    @ManyToMany (mappedBy = "categories", cascade = CascadeType.ALL)
    private List<Book> book = new ArrayList<>();
}
