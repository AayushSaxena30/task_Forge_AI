package com.company.workspace.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateProjectWithTeamRequest {
    private String title;
    private String description;
    private String domain;
    private Double budgetInRupees;
    private List<String> techStack;
    private Long managerId;
    private Long teamLeadId;
    private List<Long> memberEmployeeIds;
    private LocalDate deadline;
}
