package com.example.LibraryRestfulAPI.models;

public class Book {
    //variables
    private String bookId,Title, author,category,publicationYear;
    //default constructor
    public Book(){

    }
    //overloaded constructor
    public Book(String bookId, String title, String author, String category, String publicationYear) {
        this.bookId = bookId;
        Title = title;
        this.author = author;
        this.category = category;
        this.publicationYear = publicationYear;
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
    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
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
    public String getPublicationYear() {
        return publicationYear;
    }

    


    

}
