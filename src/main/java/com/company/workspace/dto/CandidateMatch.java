package com.company.workspace.dto;

import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CandidateMatch {
    private Long id;
    private String name;
    private String designation;
    private String department;
    private String location;
    private String avatarUrl;
    private Integer matchScore;
    private List<String> matchedSkills;
    private Integer bandwidth;
    private Double rating;
    private String suggestedRole;
    private String currentProjectTitle;
    private String availableFromDate;
    private String availabilityStatus;
}
