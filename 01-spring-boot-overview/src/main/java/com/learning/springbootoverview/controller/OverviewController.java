package com.learning.springbootoverview.controller;

import org.springframework.web.bind.annotation.*;

import com.learning.springbootoverview.model.OverviewResponse;
import com.learning.springbootoverview.service.OverviewService;

@RestController
@RequestMapping("/api")
public class OverviewController {

    private final OverviewService overviewService;

    public OverviewController(OverviewService overviewService) {
        this.overviewService = overviewService;
    }

    @GetMapping("/overview")
    public OverviewResponse getOverview() {
        return overviewService.getOverview();
    }

    @GetMapping("/message")
    public String getMessage() {
        return overviewService.getMessage();
    }
}