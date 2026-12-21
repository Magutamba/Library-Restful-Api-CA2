package com.example.LibraryRestfulAPI.models;

public class Loan {
    //variables
    private String memberId,bookId;

    //default constructor
    public Loan(){

    }
    //overloaded constructor
    public Loan(String memberId, String bookId) {
        this.memberId = memberId;
        this.bookId = bookId;
    }
    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }
    public void setBookId(String bookId) {
        this.bookId = bookId;
    }
    public String getMemberId() {
        return memberId;
    }
    public String getBookId() {
        return bookId;
    }

    
}
