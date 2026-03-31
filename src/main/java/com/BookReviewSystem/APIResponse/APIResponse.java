package com.BookReviewSystem.APIResponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Data
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class APIResponse<T> {
    private String status;

    private Integer statusCode;
    private String msg;

    private T data;

    public APIResponse(String success, HttpStatus status, String msg, T details) {
        this.status = success;
        this.msg = msg;
        this.statusCode = status.value();
        this.data = details;
    }
}
