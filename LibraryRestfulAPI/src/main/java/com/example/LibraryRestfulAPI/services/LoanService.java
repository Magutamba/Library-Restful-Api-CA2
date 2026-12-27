package com.example.LibraryRestfulAPI.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.LibraryRestfulAPI.data.LibraryRepository;
import com.example.LibraryRestfulAPI.models.Loan;
import com.example.LibraryRestfulAPI.models.Book;

@Service
public class LoanService {
    private LibraryRepository libraryRepository;
    //dependency injection of the LibraryRepository into the member service
    public LoanService(LibraryRepository libraryRepository){
        this.libraryRepository = libraryRepository;
    }

    //chech if member exists
    public boolean memberExists(String memberId){
        return libraryRepository.getMembers().containsKey(memberId);
    }
    //check if book exists
    public boolean bookExists(String bookId){
        return libraryRepository.getBooks().containsKey(bookId);
    }
    //check if member already as book on loan exists
    public boolean loanExists(String memberId,String bookId){
        return libraryRepository.getLoans().values().stream()
        .anyMatch(loan -> loan.getMemberId().equalsIgnoreCase(memberId) &&
         loan.getBookId().equalsIgnoreCase(bookId));
    }
    //check if a book is currently on loan
    public boolean isBookOnLoan(String bookId){
        return libraryRepository.getLoans().values().stream()
        .anyMatch(loan -> loan.getBookId().equalsIgnoreCase(bookId));
    }
    //create a new book loan
    public Optional<Loan> createLoan(String memberId, String bookId){
        if(!memberExists(memberId) || !bookExists(bookId) || loanExists(memberId, bookId) 
            || isBookOnLoan(bookId)){
            return Optional.empty();
        }
        Loan loan = new Loan(memberId,bookId);
        String loanKey = memberId +"-"+bookId;
        libraryRepository.getLoans().put(loanKey.toLowerCase(),loan);
        return Optional.of(loan);
    }
    //retrieve a specific loan
    public List<Loan> getLoansByBookId(String bookId){
        return libraryRepository.getLoans().values().stream()
                .filter(loan -> loan.getBookId().equalsIgnoreCase(bookId)).toList();
    }
    //retrieve all loans for a specific member
    public List<Book> getAllLoansByMember(String memberId){
        return libraryRepository.getLoans().values().stream()
                .filter(loan -> loan.getMemberId().equalsIgnoreCase(memberId))
                .map(loan -> libraryRepository.getBooks().get(loan.getBookId()))
                .toList();
    }
    //cancel a loan
    public Optional<Loan> cancelLoan(String memberId, String bookId){
       String loanKey = memberId + "-" + bookId;
       //remove will return a null if loan doesn't exist
       Loan removedLoan = libraryRepository.getLoans().remove(loanKey.toLowerCase());
       //optional still as local cancelled loan object that was removed
       //returned to controller to confirm deletion was successful
       return Optional.ofNullable(removedLoan);
    }
}
