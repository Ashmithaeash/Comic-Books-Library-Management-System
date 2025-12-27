package com.examly.springapp.service;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberService{

    @Autowired
    private MemberRepo memberRepo;

    public Member addMember(Member member){
        return memberRepo.save(member);
    }

    public List<Member> getAllMembers(){
        return memberRepo.findAll();
    }

    public Optional<Member> getMemberById(Long id){
        return memberRepo.findById(id);
    }

    public Member updateMember(Long id, Member member) {
        Member existing = memberRepo.findById(id).orElseThrow();       
        existing.setName(member.getName());
        existing.setPhone(member.getPhone());
        existing.setEmail(member.getEmail());    
        return memberRepo.save(existing);
    }

    public List<Member> getMembersByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }

    public Optional<Member> getMemberByEmail(String email) {
        return memberRepo.findByEmail(email);
    }

}

