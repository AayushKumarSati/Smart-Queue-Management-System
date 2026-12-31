package com.smartqueue.Smart_Queue.DTO;


//Only 5 features enough for right now in admin dashboard
//Total Users
//Total Appointments
//Today's Appointments
//Total Services
//Waiting Tokens

public class AdminDashboardRespose {
    private long totalUsers;
    private long totalAppointments;
    private long todayAppointments;
    private long totalServices;
    private long waitingTokens;

    public AdminDashboardRespose() {
    }

    public AdminDashboardRespose(long totalUsers, long totalAppointments, long todayAppointments, long totalServices, long waitingTokens) {
        this.totalUsers = totalUsers;
        this.totalAppointments = totalAppointments;
        this.todayAppointments = todayAppointments;
        this.totalServices = totalServices;
        this.waitingTokens = waitingTokens;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalAppointments() {
        return totalAppointments;
    }

    public void setTotalAppointments(long totalAppointments) {
        this.totalAppointments = totalAppointments;
    }

    public long getTodayAppointments() {
        return todayAppointments;
    }

    public void setTodayAppointments(long todayAppointments) {
        this.todayAppointments = todayAppointments;
    }

    public long getTotalServices() {
        return totalServices;
    }

    public void setTotalServices(long totalServices) {
        this.totalServices = totalServices;
    }

    public long getWaitingTokens() {
        return waitingTokens;
    }

    public void setWaitingTokens(long waitingTokens) {
        this.waitingTokens = waitingTokens;
    }
}
