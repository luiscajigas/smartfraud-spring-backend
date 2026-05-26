package com.smartfraud.controller;

import com.smartfraud.dto.DashboardDTO;
import com.smartfraud.service.IDashboardService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {
    private final IDashboardService dashboardService;

    public DashboardController(IDashboardService dashboardService) {
        this.dashboardService = dashboardService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALISTA')")
    @GetMapping("/stats")
    public DashboardDTO stats() {
        return dashboardService.stats();
    }
}
