package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;

@Service
public class FineService {

    @Autowired
    private FineRepo fineRepo;

    public Fine addFine(Fine fine) {
        return fineRepo.save(fine);
    }

    public List<Fine> getAllFines() {
        return fineRepo.findAll();
    }

    public Optional<Fine> getFineById(Long id) {
        return fineRepo.findById(id);
    }
}

