package com.BookReviewSystem.Controller;

import com.BookReviewSystem.APIResponse.APIResponse;
import com.BookReviewSystem.Entity.Book;
import com.BookReviewSystem.Entity.Category;
import com.BookReviewSystem.Mapper.BookMapper;
import com.BookReviewSystem.Pojo.BookAndDetails;
import com.BookReviewSystem.Pojo.BookDTO;
import com.BookReviewSystem.Pojo.CategoryDTO;
import com.BookReviewSystem.Pojo.ReviewDTO;
import com.BookReviewSystem.Repository.IBookCategory;
import com.BookReviewSystem.Repository.IBookRepository;
import com.BookReviewSystem.Repository.IBookReview;
import com.BookReviewSystem.Service.BookService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.text.MessageFormat;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200") // Angular port
@Validated
public class ControllerBookReviewSystem {
    private static final Logger log = LoggerFactory.getLogger(ControllerBookReviewSystem.class);
    @Autowired
    private BookService bookService;
    @Autowired
    private IBookReview bookReview;
    @Autowired
    private IBookCategory bookCategory;
    @Autowired
    private IBookRepository bookRepository;
    @Autowired
    private BookMapper bookMapper;
    HttpStatus status;
    @PostMapping("/books")
    public ResponseEntity<APIResponse<BookDTO>> addBook(@Valid @RequestBody BookDTO book){
        log.info("addBook API called");
        status = HttpStatus.CREATED;
        log.info("Called");
        BookDTO bookDTO = bookService.addBook(book);
        APIResponse<BookDTO> response = new APIResponse("SUCCESS", status, "Book added successfully", bookDTO);
        return ResponseEntity.status(status).body(response);
    }

    @GetMapping("/books/{bookId}")
    public ResponseEntity<APIResponse<BookDTO>> getBookDetails(@PathVariable("bookId") @NotNull(message = "Book id must not be null") @Min(value = 1, message = "Book id must be greater than 0") Long id){
        status = HttpStatus.OK;
        BookDTO details = bookService.getBookDetails(id);
        APIResponse<BookDTO> response = new APIResponse<>("SUCCESS", status, "book detail by id", details);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/books/{bookId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public APIResponse<BookAndDetails> addReviewToBook(@PathVariable("bookId") @NotNull(message = "Book id must not be null") @Min(value = 1, message = "Book id must be greater than 0") Long id, @Valid @RequestBody ReviewDTO reviewDTO){
        status = HttpStatus.CREATED;
        String response = bookService.addReviewToBook(id, reviewDTO);
        APIResponse<BookAndDetails> body = new APIResponse("SUCCESS", status, response, "");
        return body;
    }

    @GetMapping("/books/{bookId}/rating") // rating mean for bookId avg rating return
    public ResponseEntity<APIResponse<Double>> getAverageRating(@PathVariable("bookId") @NotNull(message = "Book id must not be null") @Min(value = 1, message = "Book id must be greater than 0") Long bookId){
        status = HttpStatus.OK;
        Double response = bookService.getBookAverageRating(bookId);
        APIResponse body = new APIResponse("SUCCESS", status, MessageFormat.format("Your book id is {0} for rating {1}", bookId, response), response);
        return ResponseEntity.status(HttpStatus.OK).body(body);
    }

    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<APIResponse> deleteBookById(@PathVariable("bookId") @NotNull(message = "Book id must not be null") @Min(value = 1, message = "Book id must be greater than 0") Long bookId){
        status = HttpStatus.OK;
        bookService.deleteBook(bookId);
        APIResponse body = new APIResponse("SUCCESS", status, "Book deleted successfully.", "");
        return ResponseEntity.status(HttpStatus.OK).body(body);
    }

    @GetMapping("/bookByCategory")
    public ResponseEntity<APIResponse<List<BookDTO>>> getBookByCategory(@RequestParam("category") @NotBlank(message = "Book category is required") String name){
        status = HttpStatus.OK;
        List<BookDTO> response = bookService.getBookByCategory(name);
        APIResponse body = new APIResponse("SUCCESS", status, "Get the book by it's category successfully.", response);
        return ResponseEntity.status(HttpStatus.OK).body(body);
    }

    @GetMapping("/categories")
    public List<CategoryDTO> getCategories() {
        System.out.println(bookCategory.findAll());
        return bookService.getAllCategories();
    }

    @GetMapping("/books")
    public List<BookDTO> getBooks() {
        return bookRepository.findAll().stream().map(book -> new BookDTO(book.getTitle(), book.getAuthor(), book.getPublishedDate())).toList();
    }
}
