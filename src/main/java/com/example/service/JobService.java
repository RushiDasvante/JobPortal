package com.example.service;

import com.example.dto.JobRequestDTO;
import com.example.dto.JobResponseDTO;
import com.example.dto.JobPageResponseDTO;
import com.example.exception.ResourceNotFoundException;
import com.example.model.Job;
import com.example.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class JobService {

    private final JobRepository jobRepository;

    @Autowired
    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public JobResponseDTO createJob(JobRequestDTO request) {
        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCompanyName(request.getCompanyName());
        job.setLocation(request.getLocation());
        job.setTechnologies(request.getTechnologies());
        job.setSalaryRange(request.getSalaryRange());
        job.setPostedDate(LocalDate.now());

        jobRepository.save(job);

        return toDTO(job);
    }

    public JobPageResponseDTO getAllJobs(
            String title,
            String technology,
            String keyword,
            String location,
            int page,
            int size,
            String sortBy,
            String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Job> jobPage = jobRepository.findAll(pageable);

        List<JobResponseDTO> filteredJobs = jobPage.getContent().stream()
                .filter(job -> title == null || job.getTitle().toLowerCase().contains(title.toLowerCase()))
                .filter(job -> technology == null || job.getTechnologies().stream()
                        .anyMatch(t -> t.toLowerCase().contains(technology.toLowerCase())))
                .filter(job -> keyword == null ||
                        job.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                        job.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .filter(job -> location == null || job.getLocation().equalsIgnoreCase(location))
                .map(this::toDTO)
                .toList();

        return new JobPageResponseDTO(
                filteredJobs,
                page,
                size,
                jobPage.getTotalElements(),
                jobPage.getTotalPages()
        );
    }
    // Bulk job posting 
    public List<JobResponseDTO> createJobs(List<JobRequestDTO> jobRequests) {
        List<JobResponseDTO> responses = new ArrayList<>();

        for (JobRequestDTO request : jobRequests) {
            JobResponseDTO response = createJob(request); // reuse single job method
            responses.add(response);
        }
		return null;

        //return responses;
    }
    
    public JobResponseDTO getJobById(String id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
        return toDTO(job);
    }

    public JobResponseDTO updateJob(String id, JobRequestDTO request) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setCompanyName(request.getCompanyName());
        job.setLocation(request.getLocation());
        job.setTechnologies(request.getTechnologies());
        job.setSalaryRange(request.getSalaryRange());

        jobRepository.save(job);
        return toDTO(job);
    }

    public void deleteJob(String id) {
        if (!jobRepository.existsById(id)) {
            throw new ResourceNotFoundException("Job not found with id: " + id);
        }
        jobRepository.deleteById(id);
    }

    private JobResponseDTO toDTO(Job job) {
        return new JobResponseDTO(
                job.getId(),
                job.getTitle(),
                job.getDescription(),
                job.getCompanyName(),
                job.getLocation(),
                job.getTechnologies(),
                job.getPostedDate(),
                job.getSalaryRange()
        );
    }
}
