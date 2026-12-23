package com.example.LibraryRestfulAPI.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.LibraryRestfulAPI.models.Loan;
import com.example.LibraryRestfulAPI.services.LoanService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService){
        this.loanService = loanService;
    }

    //add loan
    @PostMapping("/books/{bookId}/loans/{memberId}")
    public ResponseEntity<Object> addLoan(@PathVariable String memberId, @PathVariable String bookId) {
        /*
           a wrapper object that may or may not contain a non-null value. It is used to
           represent
           the presence or absence of a value, and to avoid null pointer exceptions.
         */
        if(!loanService.memberExists(memberId) || !loanService.bookExists(bookId)){
            return new ResponseEntity<>("Member or Book does not exist", HttpStatus.NOT_FOUND);
        }
        Optional<Loan> createdLoan = loanService.createLoan(memberId, bookId);
        if(createdLoan.isPresent()){
            return new ResponseEntity<>(createdLoan.get(), HttpStatus.CREATED);
        }
        return new ResponseEntity<>("Loan already exists", HttpStatus.CONFLICT);
    }

    //get specific loan by memberId
    @GetMapping("/books/{bookId}/loans")
    public ResponseEntity<Object> getLoansByBook(@PathVariable String bookId) {
        if(!loanService.bookExists(bookId)){
            return new ResponseEntity<>("Book with "+bookId+" not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(loanService.getLoansByBookId(bookId), HttpStatus.OK);
        
    }

    //get member who as loans
    @GetMapping("/members/{memberId}/loans")
    public ResponseEntity<Object>  getLoansByMember(@PathVariable String memberId){
        if(!loanService.memberExists(memberId)){
            // map ensures that the error message is a JSON error object, key and value pair rather than a string
            return new ResponseEntity<>(Map.of("error","Member with "+memberId+" does not exist"), HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(loanService.getAllLoansByMember(memberId), HttpStatus.OK);
    }
    
    //delete loan
    @DeleteMapping("/books/{bookId}/loans/{memberId}")
    public ResponseEntity<Object> cancellLoan(@PathVariable String memberId, @PathVariable String bookId){
        Optional<Loan> cancelled = loanService.cancelLoan(memberId, bookId);
        if(cancelled.isPresent()){
            return new ResponseEntity<>(cancelled.get(), HttpStatus.OK);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","This loan doesn't exist"), HttpStatus.NOT_FOUND); 
    }  
}
