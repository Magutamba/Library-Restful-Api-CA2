package com.example.LibraryRestfulAPI.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.LibraryRestfulAPI.models.Member;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RequestMapping("/members")
@RestController
public class MemberController {
    
    @GetMapping("{memberId}")
    public ResponseEntity<Member> getMember(@PathVariable String memberId){
        MemberService ms =. ms.getMember(memberId);
        return ResponseEntity<>()
    }
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
     
}
