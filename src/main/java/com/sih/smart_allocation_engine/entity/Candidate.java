package com.sih.smart_allocation_engine.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "candidates")
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Database-la irukura 'full_name' column-ai code-oda sync panna intha annotation mukkiyam
    @Column(name = "full_name")
    private String name;

    private String email;
    private String password;
    private String qualification;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "candidate_skills", joinColumns = @JoinColumn(name = "candidate_id"))
    @Column(name = "skill")
    private List<String> skills;

    @Column(name = "preferred_region") // Database schema matching validation
    private String preferredRegion;

    @Column(name = "is_allocated") // Database naming convention safety configuration
    private boolean isAllocated;

    // --- Constructors ---
    public Candidate() {
    }

    public Candidate(Long id, String name, String email, String password, String qualification, List<String> skills, String preferredRegion, boolean isAllocated) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.qualification = qualification;
        this.skills = skills;
        this.preferredRegion = preferredRegion;
        this.isAllocated = isAllocated;
    }

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public String getPreferredRegion() {
        return preferredRegion;
    }

    public void setPreferredRegion(String preferredRegion) {
        this.preferredRegion = preferredRegion;
    }

    public boolean isAllocated() {
        return isAllocated;
    }

    public void setAllocated(boolean isAllocated) {
        this.isAllocated = isAllocated;
    }
}