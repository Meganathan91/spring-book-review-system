package com.BookReviewSystem.Pojo;

import com.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.Entity.Category;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class CategoryDTO {
    private Long id;
    @NotBlank(message = "Book category must not empty")
    private String name;

    public CategoryDTO(Long id, String name) {
        this.id = id;
        this.name = name;
    }
}
