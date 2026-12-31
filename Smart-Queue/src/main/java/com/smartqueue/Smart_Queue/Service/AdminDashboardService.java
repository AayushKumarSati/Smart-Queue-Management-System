package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.AdminDashboardRespose;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Repository.AdminDashboardRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class AdminDashboardService {

    private final AdminDashboardRepo adminDashboardRepo;

    @Autowired

    public AdminDashboardService(AdminDashboardRepo adminDashboardRepo) {
        this.adminDashboardRepo = adminDashboardRepo;
    }

    public AdminDashboardRespose getDashboardData() {
        long totalUsers = adminDashboardRepo.countTotalUsers();
        long totalAppointment = adminDashboardRepo.countTotalAppointments();
        long totalServices = adminDashboardRepo.countTotalServices();
        long totalTodayAppointments = adminDashboardRepo.countTodayAppointments(LocalDate.now());
        long waitingTokens = adminDashboardRepo.countByTokenStatus(TokenStatus.WAITING);

        System.out.println("Total users: " + totalUsers);
        System.out.println("Total appointments: " + totalAppointment);
        System.out.println("Total services: " + totalServices);
        System.out.println("Total today appointments: " + totalTodayAppointments);
        System.out.println("Total waiting tokens: " + waitingTokens);

        return new AdminDashboardRespose(
                totalUsers, totalAppointment, totalServices, totalTodayAppointments, waitingTokens
        );

    }
}
