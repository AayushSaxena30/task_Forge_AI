package com.company.workspace.controller;

import com.company.workspace.dto.TeamRecommendationRequest;
import com.company.workspace.dto.TeamRecommendationResponse;
import com.company.workspace.service.AiMatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
public class AiTeamBuilderController {

    @Autowired
    private AiMatchingService aiMatchingService;

    @PostMapping("/recommend-team")
    public TeamRecommendationResponse recommendTeam(@RequestBody TeamRecommendationRequest request) {
        return aiMatchingService.recommendTeam(request);
    }
}
