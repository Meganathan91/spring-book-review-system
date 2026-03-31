package com.BookReviewSystem.Pojo;

import com.BookReviewSystem.Constant.ConstantEnum;
import com.BookReviewSystem.Entity.Category;
import com.BookReviewSystem.Entity.Review;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class BookDTO {
    private Long id;
    @NotBlank
    @Size(min = 5, max = 100, message = "Book title between 5 to 100 characters")
    private String title;
    @NotBlank(message = "Author name must not empty")
    private String author;
    private LocalDate publishedDate;
    private ConstantEnum genre;
    private BookAndDetails bookDetail;
    @Valid
    @NotEmpty (message = "Review must not empty")
    private List<ReviewDTO> review;

    @NotEmpty (message = "Category must not empty")
    private List<String> categories;

    public BookDTO(String title, String author, LocalDate localDate) {
        this.title = title;
        this.author = author;
        this.publishedDate = localDate;
    }
}