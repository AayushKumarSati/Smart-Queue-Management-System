package com.smartqueue.Smart_Queue.DTO;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class ServicesRequest {
    @NotBlank(message = "Service name is required")
    private String serviceName;

    @NotBlank(message = "Service description is required")
    private String serviceDescription;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    private Integer duration;

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", message = "Price/Charges cannot be negative ")
    private BigDecimal servicePrice;

    //default constructor with no parameter
    public ServicesRequest() {
    }

    //generate constructor and getter and setter


    public ServicesRequest(String serviceName, String serviceDescription, Integer duration, BigDecimal servicePrice) {
        this.serviceName = serviceName;
        this.serviceDescription = serviceDescription;
        this.duration = duration;
        this.servicePrice = servicePrice;

    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    public void setServiceDescription(String serviceDescription) {
        this.serviceDescription = serviceDescription;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public BigDecimal getServicePrice() {
        return servicePrice;
    }

    public void setServicePrice(BigDecimal servicePrice) {
        this.servicePrice = servicePrice;
    }
}
