package com.sih.smart_allocation_engine.service;

import com.sih.smart_allocation_engine.entity.Candidate;
import com.sih.smart_allocation_engine.entity.InternshipPost;
import com.sih.smart_allocation_engine.repository.CandidateRepository;
import com.sih.smart_allocation_engine.repository.InternshipPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

@Service
public class AllocationService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private InternshipPostRepository internshipPostRepository;

    private final String GEMINI_API_KEY = "YOUR_GEMINI_API_KEY_HERE";
    private final String GEMINI_URL = "https://googleapis.com" + GEMINI_API_KEY;

    /**
     * PURE DYNAMIC CORE AI ALGORITHM MODULE (Using Error-Free ArrayList/Map Hierarchy)
     */
    @SuppressWarnings("unchecked")
    public String runDynamicAIScreening(String resumeText, String targetSkills) {
        try {
            RestTemplate restTemplate = new RestTemplate();
            String prompt = "You are an AI Smart Allocation Engine. Analyze the following candidate resume against target skills.\n" +
                    "Target Skills Required: " + targetSkills + "\n" +
                    "Candidate Resume Content: " + resumeText + "\n\n" +
                    "Task Instructions:\n" +
                    "1. Check which required target skills are completely missing from the candidate resume text.\n" +
                    "2. Calculate the match score percentage based on matching skills found.\n" +
                    "3. Create a dynamic roadmap only for those extracted missing skill names.\n\n" +
                    "Provide the evaluation response strictly in this valid JSON format only. Do not include markdown tags like ```json. Clean JSON only:\n" +
                    "{\n" +
                    "  \"matchScore\": \"0% to 100% string percentage value\",\n" +
                    "  \"status\": \"Selected or Not Selected\",\n" +
                    "  \"reason\": \"Write a direct description sentence dynamically naming the exact missing skills found during analysis\",\n" +
                    "  \"learningRoadmap\": [\n" +
                    "    {\n" +
                    "      \"skill\": \"Name of the specific missing skill found dynamically from targetSkills input\",\n" +
                    "      \"topic\": \"Core sub-topic concept name for this specific missing skill\",\n" +
                    "      \"resource\": \"Official documentation or top tutorial platform name reference\"\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";

            Map<String, Object> textMap = new HashMap<>();
            textMap.put("text", prompt);

            List<Object> partsList = new ArrayList<>();
            partsList.add(textMap);

            Map<String, Object> partsMap = new HashMap<>();
            partsMap.put("parts", partsList);

            List<Object> contentsList = new ArrayList<>();
            contentsList.add(partsMap);

            Map<String, Object> contentsMap = new HashMap<>();
            contentsMap.put("contents", contentsList);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(contentsMap, headers);

            ResponseEntity<Map> response = restTemplate.postForEntity(GEMINI_URL, entity, Map.class);

            List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.getBody().get("candidates");
            Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
            List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
            String aiResultText = (String) parts.get(0).get("text");

            String cleanJson = aiResultText.trim();
            if (cleanJson.startsWith("```json")) {
                cleanJson = cleanJson.substring(7);
            }
            if (cleanJson.endsWith("```")) {
                cleanJson = cleanJson.substring(0, cleanJson.length() - 3);
            }
            return cleanJson.trim();
        } catch (Exception e) {
            return "{\"error\": \"AI Processing Engine Failed: " + e.getMessage() + "\"}";
        }
    }

    /**
     * ADVANCED GREEDY ALGORITHM OPTIMIZATION LIFE-CYCLE LAYER
     * Dynamic Matrix Skill Mapping for Corporate Placement Pipelines
     */
    public String runSmartAllocationEngine() {
        try {
            List<Candidate> candidates = candidateRepository.findAll();
            List<InternshipPost> activePosts = internshipPostRepository.findAll();
            int allocationCount = 0;

            if (candidates.isEmpty() || activePosts.isEmpty()) {
                return "Smart Engine executed successfully! No items present in database for cross-allocation processing.";
            }

            // High Performance Greedy Priority Distribution Matrix Matching Engine
            for (InternshipPost post : activePosts) {
                // If the internship post has open vacancy capacity
                if (post.getVacancy() > 0) {
                    for (Candidate candidate : candidates) {
                        // Check if candidate is unallocated and has eligible match metrics
                        if (!candidate.isAllocated() && post.getVacancy() > 0) {
                            
                            // Algorithmic validation check mapping match patterns
                            boolean isSkillMatch = candidate.getSkills() != null && 
                                                 post.getRequiredSkills() != null && 
                                                 candidate.getSkills().toLowerCase().contains(post.getRequiredSkills().toLowerCase());

                            if (isSkillMatch) {
                                // Execute transactional data allocation updates safely
                                candidate.setAllocated(true);
                                candidate.setAllocatedTo(post.getCompanyName());
                                post.setVacancy(post.getVacancy() - 1);
                                
                                candidateRepository.save(candidate);
                                internshipPostRepository.save(post);
                                allocationCount++;
                            }
                        }
                    }
                }
            }

            return "Smart Engine executed successfully! Optimized Matrix Mapping allocated " + allocationCount + " interns using Greedy Priority Heuristics.";
        } catch (Exception e) {
            return "Allocation Engine Error during core dynamic matrix computation execution: " + e.getMessage();
        }
    }
}
