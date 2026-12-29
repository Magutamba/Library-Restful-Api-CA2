package com.example.LibraryRestfulAPI.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.LibraryRestfulAPI.models.Book;
import com.example.LibraryRestfulAPI.services.BookService;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    // dependency injection of the book service into the controller
    public BookController(BookService bookService ){
        this.bookService = bookService;
    }
    //add a new book
    @PostMapping()
    public ResponseEntity<Object> addBook(@RequestBody Book book){
        /*
           a wrapper object that may or may not contain a non-null value. It is used to
           represent
           the presence or absence of a value, and to avoid null pointer exceptions.
         */
        Optional<Book> createdBook = bookService.addBook(book.getBookId(), book.getTitle(), book.getAuthor(), book.getCategory(), book.getPublicationYear());
        if(createdBook.isPresent()){
            return new ResponseEntity<>(createdBook.get(), HttpStatus.CREATED);

        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Book with Id:"+book.getBookId()+" already exists."), HttpStatus.CONFLICT);
        
    }
    //retrieve an individual book
    @GetMapping("/{bookId}")
    public ResponseEntity<Object> getBook(@PathVariable String bookId){
         /*
         a wrapper object that may or may not contain a non-null value. It is used to represent
         the presence or absence of a value, and to avoid null pointer exceptions.
         */
        Optional<Book> book = bookService.getBook(bookId);
        if(book.isPresent()){
            return new ResponseEntity<>(book.get(), HttpStatus.OK);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Book with Id:"+bookId+" does not exist."), HttpStatus.NOT_FOUND); 
    }

    // retrieve all books
    @GetMapping()
    public ResponseEntity<Object> getAllBooks(@RequestParam(required = false)String author, @RequestParam(required = false)String category){
        return new ResponseEntity<>(bookService.getAllBooks(author, category), HttpStatus.OK);
    }

    //update book
    @PutMapping("/{bookId}")
    public ResponseEntity<Object> updateBook(@PathVariable String bookId, @RequestBody Book book){
        Optional<Book> updatedBook = bookService.updateBook(bookId, book.getTitle(), book.getAuthor(), book.getCategory(), book.getPublicationYear());
        if(updatedBook.isPresent()){
            return new ResponseEntity<>(updatedBook.get(), HttpStatus.OK);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Book with Id:"+bookId+" does not exist."),HttpStatus.NOT_FOUND);
    }

    //delete book
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Object> deleteBook(@PathVariable String bookId){
        Optional<Book> deletedBook = bookService.deleteBook(bookId);
        if(deletedBook.isPresent()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Book with Id:"+bookId+" does not exist."), HttpStatus.NOT_FOUND);
    }
}
