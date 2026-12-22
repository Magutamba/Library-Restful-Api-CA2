package com.example.LibraryRestfulAPI.services;

import org.springframework.stereotype.Service;

import com.example.LibraryRestfulAPI.data.LibraryRepository;

@Service
public class LoanService {
    private LibraryRepository libraryRepository;
    //dependency injection of the LibraryRepository into the member service
    public LoanService(LibraryRepository libraryRepository){
        this.libraryRepository = libraryRepository;
    }
}
