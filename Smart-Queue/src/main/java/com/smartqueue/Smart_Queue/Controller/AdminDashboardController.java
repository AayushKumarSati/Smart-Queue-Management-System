package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.DTO.AdminDashboardRespose;
import com.smartqueue.Smart_Queue.Service.AdminDashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    @Autowired

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardRespose> getDashboard() {

        return ResponseEntity.ok(adminDashboardService.getDashboardData());

    }
}
