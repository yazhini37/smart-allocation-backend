package com.sih.smart_allocation_engine.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "internship_posts")
public class InternshipPost {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    
    @Column(name = "company_name")
    private String companyName;

    // Database relation schema mapping for Required Skills list
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "internship_required_skills", joinColumns = @JoinColumn(name = "internship_id"))
    @Column(name = "required_skill")
    private List<String> requiredSkills;

    private String region;
    
    @Column(name = "vacancy_count")
    private int vacancyCount;

    // --- Constructors Layout Section ---
    public InternshipPost() {
    }

    public InternshipPost(Long id, String title, String companyName, List<String> requiredSkills, String region, int vacancyCount) {
        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.requiredSkills = requiredSkills;
        this.region = region;
        this.vacancyCount = vacancyCount;
    }

    // --- Getters and Setters Section ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    // Intha mapping method thaan compile error-ai absolute-aa fix pannum
    public List<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void setRequiredSkills(List<String> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getVacancyCount() {
        return vacancyCount;
    }

    public void setVacancyCount(int vacancyCount) {
        this.vacancyCount = vacancyCount;
    }
}