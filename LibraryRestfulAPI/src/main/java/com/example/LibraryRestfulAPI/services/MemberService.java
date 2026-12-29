package com.example.LibraryRestfulAPI.services;

import java.util.ArrayList;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.LibraryRestfulAPI.data.LibraryRepository;
import com.example.LibraryRestfulAPI.models.Member;

@Service
public class MemberService {
    private LibraryRepository libraryRepository;
    //dependency injection of the LibraryRepository into the member service
    public MemberService(LibraryRepository libraryRepository) {
        this.libraryRepository = libraryRepository;

    }

    // create a new member
    public Optional<Member>  createMember(String memberId, String memberName) {
        if(libraryRepository.getMembers().containsKey(memberId)){
            return Optional.empty();
        }

        Member member = new Member(memberId, memberName);
        libraryRepository.getMembers().put(memberId, member);
        return  Optional.of(member);
    }

    // get a specific member
    //optional prevents null pointer exception when member does not exist
    public Optional<Member> getMember(String memberId) {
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
        /*ofNullable is used to wrap the member object in an Optional
         which can be empty if the member does not exist.
         This prevents null pointer exceptions when trying to access the member object.
        */
        return Optional.ofNullable(member);
    }

    // delete a member
    public Optional<Member> deleteMember(String memberId) {
        Member member = libraryRepository.getMembers().get(memberId);
        if (member == null) {
            return Optional.empty();
        }
        libraryRepository.removeAllLoansByMember(memberId);
        libraryRepository.getMembers().remove(memberId);
        //optional still as local member object that was removed
        //returned to controller to confirm deletion was successful
        return Optional.of(member);
    }

    // retrieve all members
    public ArrayList<Member> getAllMembers() {
        //return a new arraylist of all members
        //an empty arrayList is automatically returned of there are no members in the hashmap
        return new ArrayList<>(libraryRepository.getMembers().values());
    }

}
