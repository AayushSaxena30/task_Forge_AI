package com.company.workspace.service;

import com.company.workspace.dto.CandidateMatch;
import com.company.workspace.dto.TeamRecommendationRequest;
import com.company.workspace.dto.TeamRecommendationResponse;
import com.company.workspace.model.Employee;
import com.company.workspace.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AiMatchingService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public TeamRecommendationResponse recommendTeam(TeamRecommendationRequest request) {
        List<Employee> allEmployees = employeeRepository.findAll();
        List<String> reqTech = request.getTechStack() != null ? request.getTechStack() : Collections.emptyList();
        int requestedSize = request.getTeamSize() != null ? request.getTeamSize() : 4;

        List<CandidateMatch> candidateMatches = new ArrayList<>();

        for (Employee emp : allEmployees) {
            if (emp.getRole() == com.company.workspace.model.Role.CEO) {
                continue; // Skip CEO from dev team recommendations
            }

            List<String> empSkills = Arrays.stream(emp.getSkills().split(","))
                    .map(String::trim)
                    .collect(Collectors.toList());

            List<String> matchedSkills = new ArrayList<>();
            int skillPoints = 0;

            for (String tech : reqTech) {
                for (String empSkill : empSkills) {
                    if (empSkill.equalsIgnoreCase(tech) || empSkill.toLowerCase().contains(tech.toLowerCase()) || tech.toLowerCase().contains(empSkill.toLowerCase())) {
                        if (!matchedSkills.contains(empSkill)) {
                            matchedSkills.add(empSkill);
                            skillPoints += 25;
                        }
                    }
                }
            }

            // Calculate overall score (0 to 100)
            // 40% skills + 30% bandwidth + 20% rating + 10% base suitability
            int skillScore = Math.min(40, skillPoints);
            int bandwidthScore = (int) Math.round((emp.getBandwidth() / 100.0) * 30);
            int ratingScore = (int) Math.round((emp.getRating() / 5.0) * 20);
            int baseScore = 10;

            int totalMatchPercentage = Math.min(99, skillScore + bandwidthScore + ratingScore + baseScore);

            String suggestedRole = emp.getDesignation();

            candidateMatches.add(new CandidateMatch(
                    emp.getId(),
                    emp.getName(),
                    emp.getDesignation(),
                    emp.getDepartment(),
                    emp.getLocation(),
                    emp.getAvatarUrl(),
                    totalMatchPercentage,
                    matchedSkills,
                    emp.getBandwidth(),
                    emp.getRating(),
                    suggestedRole
            ));
        }

        // Sort candidates by match score descending
        candidateMatches.sort((a, b) -> Integer.compare(b.getMatchScore(), a.getMatchScore()));

        // Limit to requested size
        List<CandidateMatch> topTeam = candidateMatches.stream()
                .limit(requestedSize)
                .collect(Collectors.toList());

        int avgMatch = topTeam.isEmpty() ? 0 : (int) topTeam.stream().mapToInt(CandidateMatch::getMatchScore).average().orElse(0);

        String reasoning = String.format("AI selected %d top Indian engineers and designers matching required tech stack [%s] based on high skill affinity, available bandwidth, and performance ratings.",
                topTeam.size(), String.join(", ", reqTech));

        return new TeamRecommendationResponse(request.getTitle(), topTeam, reasoning, avgMatch);
    }
}
