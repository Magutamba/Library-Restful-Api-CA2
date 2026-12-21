package com.example.LibraryRestfulAPI.services;


import java.util.ArrayList;

import com.example.LibraryRestfulAPI.data.LibraryRepository;
import com.example.LibraryRestfulAPI.models.Member;

public class MemberService {
    private LibraryRepository libraryRepository;
    public MemberService(LibraryRepository libraryRepository){
        this.libraryRepository = libraryRepository;

    }
    //create a new member
    public String createMember(String memberId, String memberName){
        Member member = new Member(memberId,memberName);
        libraryRepository.getMembers().put(memberId, member);
        return member.toString();
    }
    public String updateMember(String memberId, String memberName){
        if(!libraryRepository.getMembers().containsKey(memberId)){
            return "Member with Id: "+memberId+" does not exist";
        }
        Member member = libraryRepository.getMembers().get(memberId);
        member.setMemberName(memberName);
        return member.toString();
    }
    //delete a member
    public String deleteMember(String memberId){
        if(!libraryRepository.getMembers().containsKey(memberId)){
            return "Member with Id: "+memberId+" does not exist";
        }
        libraryRepository.removeAllLoans(memberId);
        libraryRepository.getMembers().remove(memberId);
        return "Member with Id: "+memberId+" has been deleted";
    }
    //get a specific member
    public String getMember(String memberId){
        if(!libraryRepository.getMembers().containsKey(memberId)){
            return "Member with Id: "+memberId+" does not exist";
        }
        Member member = libraryRepository.getMembers().get(memberId);
        return member.toString();
    }
    //retrieve all members
    public ArrayList<Member> getAllMembers(){
        if(libraryRepository.getMembers().isEmpty()){
            return new ArrayList<>();
        }
        return new ArrayList<>(libraryRepository.getMembers().values());
    }

}
