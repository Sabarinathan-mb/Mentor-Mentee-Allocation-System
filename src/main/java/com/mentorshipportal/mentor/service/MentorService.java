package com.mentorshipportal.mentor.service;

import com.mentorshipportal.mentor.model.Mentor;
import com.mentorshipportal.mentor.repository.MentorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MentorService {
    private final MentorRepository mentorRepository;

    public MentorService(MentorRepository mentorRepository) {
        this.mentorRepository = mentorRepository;
    }

    public Mentor save(Mentor mentor) { return mentorRepository.save(mentor); }
    public List<Mentor> findAll() { return mentorRepository.findAll(); }
    public Optional<Mentor> findById(Long id) { return mentorRepository.findById(id); }
}
