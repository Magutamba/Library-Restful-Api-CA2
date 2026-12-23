package com.example.LibraryRestfulAPI.controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.LibraryRestfulAPI.models.Member;
import com.example.LibraryRestfulAPI.services.MemberService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class MemberController {

    private final MemberService memberService;

    // dependency injection of the member service into the controller
    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    // retrieve an individual member
    @GetMapping("/members/{memberId}")
    public ResponseEntity<Object> getMember(@PathVariable String memberId) {
        /*
           a wrapper object that may or may not contain a non-null value. It is used to
           represent
           the presence or absence of a value, and to avoid null pointer exceptions.
         */
        Optional<Member> member = memberService.getMember(memberId);
        if (member.isPresent()) {
            // get the member object from the optional and return it with a 200 OK status
            return new ResponseEntity<>(member.get(), HttpStatus.OK);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error", "Member with Id: " + memberId + " was not found."),
                HttpStatus.NOT_FOUND);
    }

    @GetMapping("/members")
    public ResponseEntity<List<Member>> getAllMembers() {
        return new ResponseEntity<>(memberService.getAllMembers(), HttpStatus.OK);
    }

    @PostMapping("/members")
    public ResponseEntity<Object> createMember(@RequestBody Member member) {
        /*
           a wrapper object that may or may not contain a non-null value. It is used to
           represent
           the presence or absence of a value, and to avoid null pointer exceptions.
         */
        Optional<Member> existing = memberService.createMember(member.getMemberId(), member.getMemberName());
        if (existing.isPresent()) {
            return new ResponseEntity<>(existing.get(), HttpStatus.CREATED);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Member with Id :" + member.getMemberId() + " already exists."),
                HttpStatus.CONFLICT);
    }

    @PutMapping("/members/{memberId}")
    public ResponseEntity<Object> updateMember(@PathVariable String memberId, @RequestBody Member member) {
        Optional<Member> updated = memberService.updateMember(memberId, member.getMemberName());
        if (updated.isPresent()) {
            return new ResponseEntity<>(updated.get(), HttpStatus.OK);
        }
        // map ensures that the error message is a JSON error object, key and value pair rather than a string
        return new ResponseEntity<>(Map.of("error","Member with Id: " + memberId + " couldn't be found."), HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/members/{memberId}")
    public ResponseEntity<Void> deleteMember(@PathVariable String memberId) {
        Optional<Member> deleted = memberService.deleteMember(memberId);
        if (deleted.isPresent()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

}
