package com.example.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;




public class JobRequestDTO {
    @NotBlank
    private String title;
    @NotBlank
    private String description;
    @NotBlank
    private String companyName;
    @NotBlank
    private String location;
    private List<String> technologies;
    private String salaryRange;

    // Getters & Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public List<String> getTechnologies() { return technologies; }
    public void setTechnologies(List<String> technologies) { this.technologies = technologies; }

    public String getSalaryRange() { return salaryRange; }
    public void setSalaryRange(String salaryRange) { this.salaryRange = salaryRange; }
}
