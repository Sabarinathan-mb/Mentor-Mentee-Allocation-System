package com.mentorshipportal.mentor.controller;

import com.mentorshipportal.mentor.model.Mentee;
import com.mentorshipportal.mentor.service.MenteeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mentees")
public class MenteeController {
    private final MenteeService menteeService;

    public MenteeController(MenteeService menteeService) {
        this.menteeService = menteeService;
    }

    @PostMapping
    public ResponseEntity<Mentee> create(@RequestBody Mentee mentee) {
        return ResponseEntity.ok(menteeService.save(mentee));
    }

    @GetMapping
    public ResponseEntity<List<Mentee>> list() {
        return ResponseEntity.ok(menteeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mentee> get(@PathVariable Long id) {
        return menteeService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
