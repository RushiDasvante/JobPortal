package com.example.controller;

import com.example.dto.JobPageResponseDTO;
import com.example.dto.JobRequestDTO;
import com.example.dto.JobResponseDTO;
import com.example.service.JobService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
//@RequiredArgsConstructor
//@CrossOrigin
public class JobController {

    private final JobService jobService ;
    public JobController(JobService jobService) {
        this.jobService = jobService;
    }
    @PostMapping
    public JobResponseDTO createJob(@Valid @RequestBody JobRequestDTO request) {
        return jobService.createJob(request);
    }
    
    @PostMapping("/bulk")
    public ResponseEntity<String> createJobs(@RequestBody List<JobRequestDTO> jobRequests) {
        List<JobResponseDTO> responses = jobService.createJobs(jobRequests);
        return ResponseEntity.ok(jobRequests.size()+" Jobs Created Successfully");
    }


    @GetMapping
    public JobPageResponseDTO getJobs(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String technology,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "postedDate") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return jobService.getAllJobs(title, technology, keyword, location, page, size, sortBy, sortDir);
    }

    @GetMapping("/{id}")
    public JobResponseDTO getJobById(@PathVariable String id) {
        return jobService.getJobById(id);
    }

    @PutMapping("/{id}")
    public JobResponseDTO updateJob(@PathVariable String id, @Valid @RequestBody JobRequestDTO request) {
        return jobService.updateJob(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable String id) {
        jobService.deleteJob(id);
    }
}
