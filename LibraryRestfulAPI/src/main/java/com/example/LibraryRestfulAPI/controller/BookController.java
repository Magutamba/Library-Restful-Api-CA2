package com.example.LibraryRestfulAPI.controller;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService ){
        this.bookService = bookService;
    }
}
