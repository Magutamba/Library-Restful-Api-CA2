package com.example.LibraryRestfulAPI.data;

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
    //method to remove all loans associated with a member
    public void removeAllLoansByMember(String memberId){
        loans.entrySet().removeIf(loan -> loan.getValue().getMemberId().equals(memberId));
    }
    //method to remove all loans associated with a bookId
    public void removeAllLoansByBook(String bookId){
        loans.entrySet().removeIf(loan -> loan.getValue().getBookId().equals(bookId));
    }
}
