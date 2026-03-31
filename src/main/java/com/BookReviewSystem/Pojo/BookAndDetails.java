package com.BookReviewSystem.Pojo;

import com.BookReviewSystem.Constant.ConstantEnum;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.time.LocalDate;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BookAndDetails {
    private String title;
    private String author;
    private LocalDate publishedDate;
    private ConstantEnum genre;
    private String isbn;
    private Integer pageCount;
    private String publisher;
    private Double rating;

    public BookAndDetails(String title, String author, LocalDate publishedDate, ConstantEnum genre, String isbn,
                          Integer pageCount, String publisher){
        this.title = title;
        this.author = author;
        this.publishedDate = publishedDate;
        this.genre = genre;
        this.isbn = isbn;
        this.pageCount = pageCount;
        this.publisher = publisher;
    }
}
