package com.examly.springapp.controller;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService service;

    // ADD MEMBER
    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        return new ResponseEntity<>(service.addMember(member), HttpStatus.CREATED);
    }

    // GET ALL MEMBERS
    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(service.getAllMembers());
    }

    // GET MEMBER BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return service.getMemberById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE MEMBER
    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(
            @PathVariable Long id,
            @RequestBody Member member) {

        return ResponseEntity.ok(service.updateMember(id, member));
    }

    // GET MEMBERS BY PHONE
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {
        List<Member> members = service.getMembersByPhone(phone);
        if (members.isEmpty()) {
            return ResponseEntity.status(204).body("No member found with phone: " + phone);
        }
        return ResponseEntity.ok(members);
    }

    // GET MEMBER BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<List<Member>> getMemberByEmail(@PathVariable String email) {
        return service.getMemberByEmail(email)
                .map(member -> ResponseEntity.ok(List.of(member)))
                .orElse(ResponseEntity.notFound().build());
    }
}

