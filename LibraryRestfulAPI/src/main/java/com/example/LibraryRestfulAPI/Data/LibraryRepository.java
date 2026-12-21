package com.example.LibraryRestfulAPI.Data;

import java.util.HashMap;

import org.springframework.stereotype.Repository;

import com.example.LibraryRestfulAPI.models.Book;
import com.example.LibraryRestfulAPI.models.Loan;
import com.example.LibraryRestfulAPI.models.Member;

@Repository
public class LibraryRepository {
    //member hashmap
    private HashMap<String, Member> members = new HashMap<>();
    //book hashmap
    private HashMap<String, Book> books = new HashMap<>();
    //loan hashmap
    private HashMap<String, Loan> loans = new HashMap<>();

    public HashMap<String, Member> getMembers(){
        return members;
    }

    public HashMap<String, Book> getBooks(){
        return books;
    }

    public HashMap<String, Loan> getLoans(){
        return loans;
    }
}
