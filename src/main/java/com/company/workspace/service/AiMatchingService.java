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
                continue; 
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

            int skillScore = Math.min(40, skillPoints);
            int bandwidthScore = (int) Math.round(((emp.getBandwidth() != null ? emp.getBandwidth() : 80) / 100.0) * 30);
            int ratingScore = (int) Math.round(((emp.getRating() != null ? emp.getRating() : 4.5) / 5.0) * 20);
            int baseScore = 10;

            int totalMatchPercentage = Math.min(99, skillScore + bandwidthScore + ratingScore + baseScore);

            String suggestedRole = emp.getDesignation();

            String currentProj = emp.getCurrentProjectTitle() != null ? emp.getCurrentProjectTitle() : "Available / Bench Roster";
            String availDate = emp.getAvailableFrom() != null ? emp.getAvailableFrom() : "Immediate";
            String availStatus = (emp.getBandwidth() != null && emp.getBandwidth() >= 80) ? "Immediate (High Bandwidth)" : "Allocated - Transition in 2 Weeks";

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
                    suggestedRole,
                    currentProj,
                    availDate,
                    availStatus
            ));
        }

        candidateMatches.sort((a, b) -> Integer.compare(b.getMatchScore(), a.getMatchScore()));

        List<CandidateMatch> topTeam = candidateMatches.stream()
                .limit(requestedSize)
                .collect(Collectors.toList());

        int avgMatch = topTeam.isEmpty() ? 0 : (int) topTeam.stream().mapToInt(CandidateMatch::getMatchScore).average().orElse(0);

        String reasoning = String.format("🤖 AI Recommendation Engine identified %d high-affinity talent candidates for [%s] tech stack [%s]. Evaluated skill overlap, current project allocation, and availability timelines.",
                topTeam.size(), request.getTitle() != null ? request.getTitle() : "Project", String.join(", ", reqTech));

        return new TeamRecommendationResponse(request.getTitle(), topTeam, reasoning, avgMatch);
    }

    public Map<String, String> askAiCopilot(String query) {
        Map<String, String> response = new HashMap<>();
        String lower = query.toLowerCase();

        String answer;
        if (lower.contains("available") || lower.contains("bench") || lower.contains("who is free")) {
            answer = "💡 **AI Workforce Scan**: Currently, Kavya Patel (Sr Frontend), Sneha Kulkarni (Product Designer), and Rajesh Malhotra (QA) have >80% bandwidth and can be deployed immediately to high-priority initiatives.";
        } else if (lower.contains("fintech") || lower.contains("banking") || lower.contains("upi")) {
            answer = "⚡ **Tech Stack Assessment**: For FinTech & UPI initiatives, Rohan Verma (Tech Lead) and Arjun Deshmukh (Backend Java/Spring) are optimal candidates with direct experience in NPCI payment gateways.";
        } else if (lower.contains("risk") || lower.contains("delay") || lower.contains("status")) {
            answer = "⚠️ **AI Risk Matrix**: LogiFleet India Real-Time Tracking is currently marked AT_RISK due to tight deadline (1 month remaining) and high GPS API latency. Recommend adding 1 DevOps engineer (Ishita Verma).";
        } else {
            answer = "✨ **AI Copilot Insight**: Analyzing company roster (11 total engineers/leads across 4 domains). Recommend combining Spring Boot + React Native talent pools for optimal cross-platform efficiency.";
        }

        response.put("query", query);
        response.put("answer", answer);
        return response;
    }
}
