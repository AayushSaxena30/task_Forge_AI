package com.company.workspace.dto;

import java.util.List;

public class TeamRecommendationResponse {
    private String projectTitle;
    private List<CandidateMatch> recommendedTeam;
    private String matchReasoning;
    private Integer overallMatchPercentage;

    public TeamRecommendationResponse() {}

    public TeamRecommendationResponse(String projectTitle, List<CandidateMatch> recommendedTeam, String matchReasoning, Integer overallMatchPercentage) {
        this.projectTitle = projectTitle;
        this.recommendedTeam = recommendedTeam;
        this.matchReasoning = matchReasoning;
        this.overallMatchPercentage = overallMatchPercentage;
    }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }

    public List<CandidateMatch> getRecommendedTeam() { return recommendedTeam; }
    public void setRecommendedTeam(List<CandidateMatch> recommendedTeam) { this.recommendedTeam = recommendedTeam; }

    public String getMatchReasoning() { return matchReasoning; }
    public void setMatchReasoning(String matchReasoning) { this.matchReasoning = matchReasoning; }

    public Integer getOverallMatchPercentage() { return overallMatchPercentage; }
    public void setOverallMatchPercentage(Integer overallMatchPercentage) { this.overallMatchPercentage = overallMatchPercentage; }
}
