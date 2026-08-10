package com.company.workspace.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamRecommendationResponse {
    private String projectTitle;
    private List<CandidateMatch> recommendedTeam;
    private String matchReasoning;
    private Integer overallMatchPercentage;
}
