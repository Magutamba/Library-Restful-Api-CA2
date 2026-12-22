package com.example.LibraryRestfulAPI.models;

public class Book {
    //variables
    private String bookId,Title, author,category;
    //default constructor
    public Book(){

    }
    //overloaded constructor
    public Book(String bookId, String title, String author, String genre) {
        this.bookId = bookId;
        Title = title;
        this.author = author;
        this.category = genre;
    }
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }
    public void setTitle(String title) {
        Title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setCategory(String genre) {
        this.category = genre;
    }
    public String getBookId() {
        return bookId;
    }
    public String getTitle() {
        return Title;
    }
    public String getAuthor() {
        return author;
    }
    public String getCategory() {
        return category;
    }

    


    

}
