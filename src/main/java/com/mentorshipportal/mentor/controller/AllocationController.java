package com.mentorshipportal.mentor.controller;

import com.mentorshipportal.mentor.model.Allocation;
import com.mentorshipportal.mentor.service.AllocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/allocations")
public class AllocationController {
    private final AllocationService allocationService;

    public AllocationController(AllocationService allocationService) {
        this.allocationService = allocationService;
    }

    @PostMapping("/allocate/{menteeId}")
    public ResponseEntity<Allocation> allocate(@PathVariable Long menteeId) {
        return allocationService.allocate(menteeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @GetMapping
    public ResponseEntity<List<Allocation>> all() {
        return ResponseEntity.ok(allocationService.allAllocations());
    }
}
