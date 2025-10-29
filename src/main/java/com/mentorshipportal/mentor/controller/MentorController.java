package com.mentorshipportal.mentor.controller;

import com.mentorshipportal.mentor.model.Mentor;
import com.mentorshipportal.mentor.service.MentorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentors")
public class MentorController {
    private final MentorService mentorService;

    public MentorController(MentorService mentorService) {
        this.mentorService = mentorService;
    }

    @PostMapping
    public ResponseEntity<Mentor> create(@RequestBody Mentor mentor) {
        return ResponseEntity.ok(mentorService.save(mentor));
    }

    @GetMapping
    public ResponseEntity<List<Mentor>> list() {
        return ResponseEntity.ok(mentorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mentor> get(@PathVariable Long id) {
        return mentorService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
