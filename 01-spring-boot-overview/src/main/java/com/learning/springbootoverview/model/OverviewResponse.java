package com.learning.springbootoverview.model;

public class OverviewResponse {

    private String application;
    private String message;
    private String framework;
    private String status;

    public OverviewResponse(String application, String message,
                            String framework, String status) {
        this.application = application;
        this.message = message;
        this.framework = framework;
        this.status = status;
    }

    public String getApplication() {
        return application;
    }

    public String getMessage() {
        return message;
    }

    public String getFramework() {
        return framework;
    }

    public String getStatus() {
        return status;
    }
}