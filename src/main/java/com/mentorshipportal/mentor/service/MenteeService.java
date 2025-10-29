package com.mentorshipportal.mentor.service;

import com.mentorshipportal.mentor.model.Mentee;
import com.mentorshipportal.mentor.repository.MenteeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MenteeService {
    private final MenteeRepository menteeRepository;

    public MenteeService(MenteeRepository menteeRepository) {
        this.menteeRepository = menteeRepository;
    }

    public Mentee save(Mentee mentee) { return menteeRepository.save(mentee); }
    public List<Mentee> findAll() { return menteeRepository.findAll(); }
    public Optional<Mentee> findById(Long id) { return menteeRepository.findById(id); }
}
