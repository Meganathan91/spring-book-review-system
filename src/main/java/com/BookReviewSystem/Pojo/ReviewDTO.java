package com.BookReviewSystem.Pojo;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReviewDTO {
    @NotNull
    @Min(value = 1, message = "Rating minimum at least 1")
    @Max(value = 5, message = "Rating not exceed 5")
    private Integer rating;
    private String comment;
    @NotBlank (message = "Reviewer name is required.")
    private String reviewerName;
}
