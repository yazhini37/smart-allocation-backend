package com.sih.smart_allocation_engine.controller;

import com.sih.smart_allocation_engine.entity.InternshipPost;
import com.sih.smart_allocation_engine.repository.InternshipPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*")
public class InternshipPostController {

    @Autowired
    private InternshipPostRepository internshipPostRepository;

    // Postman `POST` request route accurate mapping handler setup
    @PostMapping("/create")
    public ResponseEntity<?> createInternshipPost(@RequestBody InternshipPost internshipPost) {
        try {
            InternshipPost savedPost = internshipPostRepository.save(internshipPost);
            return ResponseEntity.ok(savedPost);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error saving internship post: " + e.getMessage());
        }
    }
}