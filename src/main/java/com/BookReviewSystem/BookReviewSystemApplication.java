package com.BookReviewSystem;

import org.slf4j.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookReviewSystemApplication {
	private static final Logger log = LoggerFactory.getLogger(BookReviewSystemApplication.class);
	public static void main(String[] args) {
		SpringApplication.run(BookReviewSystemApplication.class, args);
		log.info("Application started successfully");
	}
}
