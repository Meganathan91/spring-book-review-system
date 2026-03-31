package com.BookReviewSystem.Mapper;

import com.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.Entity.Category;
import com.BookReviewSystem.Entity.Review;
import com.BookReviewSystem.Pojo.BookDTO;
import com.BookReviewSystem.Pojo.ReviewDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper (componentModel = "spring")
public interface BookMapper {
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "id", ignore = true)
    Book toEntity(BookDTO bookDTO);

    @Mapping(target = "categories", source = "categories")
    BookDTO toBookDTO(Book book);

    default List<String> map(List<Category> categories) {
        if (categories == null) return null;

        return categories.stream()
                .map(Category::getName)
                .toList();
    }

    Review toReview(ReviewDTO reviewDTO);

    List<BookDTO> getBookDTOS(List<Book> books);
}