package com.BookReviewSystem.Repository;

import com.BookReviewSystem.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface IBookReview extends JpaRepository<Review, Long> {
    @Query("select AVG(r.rating) from Review r where r.book.id = :bookId")
    Double findAverageRatingByBookId(@Param("bookId") Long bookId);
}
