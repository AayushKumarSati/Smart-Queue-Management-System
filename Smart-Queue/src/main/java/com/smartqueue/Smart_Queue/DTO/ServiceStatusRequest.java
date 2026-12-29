package com.smartqueue.Smart_Queue.DTO;


import jakarta.validation.constraints.NotNull;

public class ServiceStatusRequest {

    @NotNull(message = "Active Status is required")
    private boolean activeStatus;

    public boolean isActiveStatus() {
        return activeStatus;
    }

    public void setActiveStatus(boolean activeStatus) {
        this.activeStatus = activeStatus;
    }
}
