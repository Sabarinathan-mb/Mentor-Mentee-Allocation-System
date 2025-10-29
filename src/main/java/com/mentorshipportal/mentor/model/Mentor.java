package com.mentorshipportal.mentor.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private Integer maxMentees = 3;

    @OneToMany(mappedBy = "mentor", cascade = CascadeType.ALL)
    private List<Allocation> allocations = new ArrayList<>();

    public Mentor() {}

    public Mentor(String name, String email, Integer maxMentees) {
        this.name = name;
        this.email = email;
        this.maxMentees = maxMentees;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getMaxMentees() { return maxMentees; }
    public void setMaxMentees(Integer maxMentees) { this.maxMentees = maxMentees; }

    public List<Allocation> getAllocations() { return allocations; }
    public void setAllocations(List<Allocation> allocations) { this.allocations = allocations; }
}
