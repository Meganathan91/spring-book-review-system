package com.BookReviewSystem.exception;

import com.BookReviewSystem.APIResponse.APIResponse;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class BookReviewSystemException {

    HttpStatus status;
    @ExceptionHandler(BookCategoryNotFoundException.class)
    public ResponseEntity<APIResponse> bookCategoryNotFound(BookCategoryNotFoundException ex){
        status = HttpStatus.NOT_FOUND;
        String msg = ex.getMessage();
        APIResponse response = new APIResponse("FAILURE", status, msg, null);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse> handleValidation(MethodArgumentNotValidException ex){
        status = HttpStatus.BAD_REQUEST;
        List<String> errorFields = ex.getBindingResult().getFieldErrors().stream().map(er->er.getField()+" : "+er.getDefaultMessage()).toList();
        APIResponse response = new APIResponse("FAILURE", status, "Validation failed", errorFields);
        return ResponseEntity.status(status).body(response);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<APIResponse> handleConstraintViolation(ConstraintViolationException ex) {
        status = HttpStatus.BAD_REQUEST;
        List<String> errors = ex.getConstraintViolations().stream().map(v -> v.getPropertyPath() + ": " + v.getMessage()).toList();
        APIResponse response = new APIResponse("FAILURE", status, "", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse> handleException(Exception ex) {
        status = HttpStatus.BAD_REQUEST;
        String error = ex.getMessage();
        APIResponse response = new APIResponse("FAILURE", status, error, null);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}