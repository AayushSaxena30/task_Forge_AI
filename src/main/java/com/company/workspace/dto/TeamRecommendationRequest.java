package com.company.workspace.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeamRecommendationRequest {
    private String title;
    private String description;
    private String domain;
    private Double budgetInRupees;
    private List<String> techStack;
    private Integer teamSize;
}
