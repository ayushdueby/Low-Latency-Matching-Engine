package net.engineeringdigest.journalApp.controller;


import net.engineeringdigest.journalApp.DTO.MetricsResponseDTO;
import net.engineeringdigest.journalApp.Helper.MetricsToResponse;
import net.engineeringdigest.journalApp.entity.MatchingEngine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/metrics")
public class MetricsController{

    @Autowired private MatchingEngine matchingEngine;
    @Autowired private MetricsToResponse metricsToResponse;
    @GetMapping
    public MetricsResponseDTO getMetricsResponse()
    {
        return metricsToResponse.map(matchingEngine.getMetrics());
    }

}
