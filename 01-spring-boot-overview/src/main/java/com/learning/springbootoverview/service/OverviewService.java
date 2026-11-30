package com.learning.springbootoverview.service;

import org.springframework.stereotype.Service;

import com.learning.springbootoverview.model.OverviewResponse;

@Service
public class OverviewService {

    public OverviewResponse getOverview() {

        return new OverviewResponse(
                "Spring Boot Overview",
                "Welcome to Spring Boot!",
                "Spring Boot",
                "RUNNING"
        );
    }

    public String getMessage() {

        return "Spring Boot makes Java development easier!";
    }
}