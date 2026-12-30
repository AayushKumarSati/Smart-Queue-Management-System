package com.smartqueue.Smart_Queue.DTO;

import com.smartqueue.Smart_Queue.Enums.TokenStatus;

public class WaitingTimeCalculationResponse {
    private Long appointmentId;
    private String tokenNumber;
    private int queuePosition;
    private long estimatedWaitingTime;
    private String unit;

    public WaitingTimeCalculationResponse() {
    }

    public WaitingTimeCalculationResponse(Long appointmentId, String tokenNumber, int queuePosition, long estimatedWaitingTime, String unit) {
        this.appointmentId = appointmentId;
        this.tokenNumber = tokenNumber;
        this.queuePosition = queuePosition;
        this.estimatedWaitingTime = estimatedWaitingTime;
        this.unit = unit;
    }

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

    public int getQueuePosition() {
        return queuePosition;
    }

    public void setQueuePosition(int queuePosition) {
        this.queuePosition = queuePosition;
    }

    public long getEstimatedWaitingTime() {
        return estimatedWaitingTime;
    }

    public void setEstimatedWaitingTime(long estimatedWaitingTime) {
        this.estimatedWaitingTime = estimatedWaitingTime;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}
