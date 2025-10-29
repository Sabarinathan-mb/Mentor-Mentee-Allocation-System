package com.mentorshipportal.mentor.service;

import com.mentorshipportal.mentor.model.Allocation;
import com.mentorshipportal.mentor.model.Mentee;
import com.mentorshipportal.mentor.model.Mentor;
import com.mentorshipportal.mentor.repository.AllocationRepository;
import com.mentorshipportal.mentor.repository.MenteeRepository;
import com.mentorshipportal.mentor.repository.MentorRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class AllocationService {
    private final AllocationRepository allocationRepository;
    private final MentorRepository mentorRepository;
    private final MenteeRepository menteeRepository;

    public AllocationService(AllocationRepository allocationRepository,
                             MentorRepository mentorRepository,
                             MenteeRepository menteeRepository) {
        this.allocationRepository = allocationRepository;
        this.mentorRepository = mentorRepository;
        this.menteeRepository = menteeRepository;
    }

    public Optional<Allocation> allocate(Long menteeId) {
        Optional<Mentee> menteeOpt = menteeRepository.findById(menteeId);
        if (menteeOpt.isEmpty()) return Optional.empty();
        Mentee mentee = menteeOpt.get();
        if (mentee.getAllocation() != null) return Optional.empty();

        List<Mentor> mentors = mentorRepository.findAll();
        mentors.sort(Comparator.comparingInt(m -> m.getAllocations().size()));

        for (Mentor mentor : mentors) {
            if (mentor.getAllocations().size() < mentor.getMaxMentees()) {
                Allocation allocation = new Allocation(mentor, mentee);
                allocation = allocationRepository.save(allocation);

                mentor.getAllocations().add(allocation);
                mentee.setAllocation(allocation);
                mentorRepository.save(mentor);
                menteeRepository.save(mentee);

                return Optional.of(allocation);
            }
        }
        return Optional.empty();
    }

    public List<Allocation> allAllocations() {
        return allocationRepository.findAll();
    }
}
