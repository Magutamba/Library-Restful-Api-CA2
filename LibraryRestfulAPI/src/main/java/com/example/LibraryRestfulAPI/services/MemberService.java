package com.example.LibraryRestfulAPI.services;

import java.util.ArrayList;
import java.util.Optional;

import com.example.LibraryRestfulAPI.data.LibraryRepository;
import com.example.LibraryRestfulAPI.models.Member;

public class MemberService {
    private LibraryRepository libraryRepository;

    public MemberService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;

    }

    // create a new member
    public String createMember(String memberId, String memberName) {
        Member member = new Member(memberId, memberName);
        libraryRepository.getMembers().put(memberId, member);
        return member.toString();
    }

    // get a specific member
    //optional prevents null pointer exception when member does not exist
    public Optional<Member> getMember(String memberId) {
        if (!libraryRepository.getMembers().containsKey(memberId)) {
            return Optional.empty();
        }
        Member member = libraryRepository.getMembers().get(memberId);
        //ofNullable is used to wrap the member object in an Optional, which can be empty if the member does not exist. This prevents null pointer exceptions when trying to access the member object.
        return Optional.ofNullable(member);
    }
    //optional prevents null pointer exception when member does not exist
    public Optional<Member> updateMember(String memberId, String memberName) {
        Member member = libraryRepository.getMembers().get(memberId);
        if (member == null) {
            return Optional.empty();
        }
        member.setMemberName(memberName);
        //ofNullable is used to wrap the member object in an Optional, which can be empty if the member does not exist. This prevents null pointer exceptions when trying to access the member object.
        return Optional.ofNullable(member);
    }

    // delete a member
    public String deleteMember(String memberId) {
        if (!libraryRepository.getMembers().containsKey(memberId)) {
            return "Member with Id: " + memberId + " does not exist";
        }
        libraryRepository.removeAllLoans(memberId);
        libraryRepository.getMembers().remove(memberId);
        return "Member with Id: " + memberId + " has been deleted";
    }

    // retrieve all members
    public ArrayList<Member> getAllMembers() {
        if (libraryRepository.getMembers().isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(libraryRepository.getMembers().values());
    }

}
