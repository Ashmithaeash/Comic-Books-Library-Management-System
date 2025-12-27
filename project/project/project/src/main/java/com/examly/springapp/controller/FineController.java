package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;

@RestController
@RequestMapping("/api")
public class FineController {

    @Autowired
    private FineService fineService;

    @PostMapping("/fines")
    public Fine addFine(@RequestBody Fine fine) {
        return fineService.addFine(fine);
    }

    @GetMapping("/fines")
    public List<Fine> getAllFines() {
        return fineService.getAllFines();
    }

    @GetMapping("/fines/{id}")
    public Fine getFineById(@PathVariable Long id) {
        return fineService.getFineById(id).orElse(null);
    }
}

