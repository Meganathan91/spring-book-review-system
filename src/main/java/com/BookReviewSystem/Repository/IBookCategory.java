package com.BookReviewSystem.Repository;

import com.BookReviewSystem.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IBookCategory extends JpaRepository<Category, Long> {

    List<Category> findAllByNameIn(List<String> names);

}
