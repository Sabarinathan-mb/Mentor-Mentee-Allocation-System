package com.mentorshipportal.mentor.model;

import jakarta.persistence.*;

@Entity
public class Allocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Mentor mentor;

    @OneToOne
    private Mentee mentee;

    public Allocation() {}

    public Allocation(Mentor mentor, Mentee mentee) {
        this.mentor = mentor;
        this.mentee = mentee;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Mentor getMentor() { return mentor; }
    public void setMentor(Mentor mentor) { this.mentor = mentor; }

    public Mentee getMentee() { return mentee; }
    public void setMentee(Mentee mentee) { this.mentee = mentee; }
}
