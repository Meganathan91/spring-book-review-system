package com.BookReviewSystem.Service;

import com.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.Entity.BookDetail;
import com.BookReviewSystem.Entity.Category;
import com.BookReviewSystem.Entity.Review;
import com.BookReviewSystem.Mapper.BookMapper;
import com.BookReviewSystem.Pojo.BookDTO;
import com.BookReviewSystem.Pojo.CategoryDTO;
import com.BookReviewSystem.Pojo.ReviewDTO;
import com.BookReviewSystem.Repository.IBookCategory;
import com.BookReviewSystem.Repository.IBookDetailRepository;
import com.BookReviewSystem.Repository.IBookRepository;
import com.BookReviewSystem.Repository.IBookReview;
import com.BookReviewSystem.exception.BookCategoryNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    @Autowired
    private IBookRepository bookRepository;
    @Autowired
    private IBookCategory bookCategory;
    @Autowired
    private IBookReview bookReview;
    @Autowired
    private IBookDetailRepository bookDetailRepository;

    @Autowired
    private BookMapper bookMapper;

    Logger log = LoggerFactory.getLogger(BookService.class);

    public BookDTO addBook(BookDTO bookDTO){
        Book book = bookMapper.toEntity(bookDTO);
        if(book.getBookDetail() != null) {
            BookDetail bookDetail = book.getBookDetail();
            bookDetail.setBook(book);
        }

        if (book.getReview() != null) {
            book.getReview().forEach(r->r.setBook(book));
        }

        List<Category> categoriesEntity = bookCategory.findAllByNameIn(bookDTO.getCategories());
        List<String> categoriesList = categoriesEntity.stream().map(Category::getName).toList();
        List<String> missingCategoriesList = bookDTO.getCategories()
                .stream()
                .filter(category -> !categoriesList.contains(category)).toList();

        if (!CollectionUtils.isEmpty(missingCategoriesList))
            throw new BookCategoryNotFoundException("Categories not found " +missingCategoriesList);

        book.setCategories(categoriesEntity);

        Book bookDAO = bookRepository.save(book);
        return bookMapper.toBookDTO(bookDAO);
    }

    public BookDTO getBookDetails(Long bookId){
        Book book = bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("Book not found"));
        return bookMapper.toBookDTO(book);
    }

    public String addReviewToBook(Long bookId, ReviewDTO reviewDTO){
        Review review = bookMapper.toReview(reviewDTO);
        Book book = bookRepository.findById(bookId).orElseThrow(()->new RuntimeException("Book not found"));

        review.setBook(book);
        book.setReview(List.of(review));

        bookReview.save(review);
        return "Review added successfully";
    }

    public Double getBookAverageRating(Long bookId){
        return bookReview.findAverageRatingByBookId(bookId);
    }

    public void deleteBook(Long bookId){
        bookRepository.deleteById(bookId);
    }

    public List<BookDTO> getBookByCategory(String name){
        List<Book> books = bookRepository.findByCategoriesName(name);
        return bookMapper.getBookDTOS(books);
    }

    public List<CategoryDTO> getAllCategories(){
        List<Category> categoryList = bookCategory.findAll();
        return categoryList.stream().map(category -> new CategoryDTO(category.getId(), category.getName())).toList();
    }
}
