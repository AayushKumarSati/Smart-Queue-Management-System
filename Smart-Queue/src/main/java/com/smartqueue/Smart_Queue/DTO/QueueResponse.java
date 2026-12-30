package com.smartqueue.Smart_Queue.DTO;

import java.time.LocalDate;
import java.time.LocalTime;

public class QueueResponse {

    private Long appointmentId;
    private String tokenNumber;
    private String userName;
    private String serviceName;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private int queuePosition;

    public QueueResponse() {
    }

    public QueueResponse(Long appointmentId, String tokenNumber, String userName, String serviceName, LocalDate appointmentDate, LocalTime appointmentTime, int queuePosition) {
        this.appointmentId = appointmentId;
        this.tokenNumber = tokenNumber;
        this.userName = userName;
        this.serviceName = serviceName;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.queuePosition = queuePosition;
    }

    //getter and setter

    public Long getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(Long appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public int getQueuePosition() {
        return queuePosition;
    }

    public void setQueuePosition(int queuePosition) {
        this.queuePosition = queuePosition;
    }
}
