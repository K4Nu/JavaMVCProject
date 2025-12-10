package com.tai.controllers;

import javax.inject.Named;
import javax.enterprise.context.ApplicationScoped;

@Named(value = "applicationController")
@ApplicationScoped
public class ApplicationController {
    
    private String applicationVersion = "2025";
    
    public ApplicationController() {
    }

    public String getApplicationVersion() {
        return applicationVersion;
    }

    public void setApplicationVersion(String applicationVersion) {
        this.applicationVersion = applicationVersion;
    }
    
}
