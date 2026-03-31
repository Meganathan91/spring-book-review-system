package com.BookReviewSystem.Repository;

import com.BookReviewSystem.Entity.BookDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IBookDetailRepository extends JpaRepository<BookDetail, Long> {
}
