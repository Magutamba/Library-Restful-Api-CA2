package com.example.LibraryRestfulAPI.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.LibraryRestfulAPI.data.LibraryRepository;
import com.example.LibraryRestfulAPI.models.Book;

@Service
public class BookService {
    private LibraryRepository libraryRepository;
    //dependency injection of the LibraryRepository into the member service
    public BookService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;

    }

    //add a new book
    public Optional<Book> addBook(String bookId, String title, String author, String category, String publicationYear){
        if(libraryRepository.getBooks().containsKey(bookId)){
            return Optional.empty();
        }
        Book book = new Book(bookId, title, author, category,publicationYear);
        libraryRepository.getBooks().put(bookId, book);
        return Optional.of(book);

    }

    //retrieve book
    public Optional<Book> getBook(String bookId){
        Book book = libraryRepository.getBooks().get(bookId);
        /*
         ofNullable is used to wrap the member object in an Optional
         which can be empty if the member does not exist.
         This prevents null pointer exceptions when trying to access the book object.
         */
        return Optional.ofNullable(book);
    }

    //retrieve all books
    public List<Book> getAllBooks(String author,String category){
        //filter skips if the filter parameter is null or blank
        //stream allows one book to be processed at a time
        return libraryRepository.getBooks().values().stream()
                .filter(book -> author == null || author.isBlank() 
                   || author.trim().equalsIgnoreCase(book.getAuthor()))
                .filter(book -> category == null || category.isBlank()
                   || category.trim().equalsIgnoreCase(book.getCategory()))
                .toList();
    }
    //update book method
    public Optional<Book> updateBook(String bookId, String title, String author, String category, String publicationYear){
        Book book = libraryRepository.getBooks().get(bookId);
        if(book == null){
            return Optional.empty();
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setPublicationYear(publicationYear);
        /*ofNullable is used to wrap the book object in an Optional
          which can be empty if the member does not exist.
          This prevents null pointer exceptions when trying to access the book object.
        */
        return Optional.of(book);
    }
    //delete book method
    public Optional<Book> deleteBook(String bookId){
        Book book = libraryRepository.getBooks().get(bookId);
        if(book == null){
            return Optional.empty();
        }
        libraryRepository.removeAllLoansByBook(bookId);
        libraryRepository.getBooks().remove(bookId);
        //optional still as local book object that was removed
        //returned to controller to confirm deletion was successful
        return Optional.of(book);

    }
}
