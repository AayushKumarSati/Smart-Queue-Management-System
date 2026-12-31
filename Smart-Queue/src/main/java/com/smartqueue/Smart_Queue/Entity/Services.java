package com.smartqueue.Smart_Queue.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "services")
public class Services {
    //all available service
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    //service name
    @NotBlank(message = "Service name is required")
    @Column(nullable = false, unique = true)
    private String serviceName;

    //description for the service which you want to need
    @NotBlank(message = "Description is required")
    @Column(nullable = false)
    private String serviceDescription;

    //time of the services
    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Column(nullable = false)
    private Integer duration;


    //price for the service(service Charge)

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", message = "Price cannot be negative ")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal servicePrice;

    //service status(currently available or not
    //if db response 0 that means service cannot active else active(1)
    @Column(nullable = false)
    private Boolean active = true;

    public Services() {
    }

    public Services(Long id, String serviceName, String serviceDescription, Integer duration, BigDecimal servicePrice, Boolean active) {
        this.id = id;
        this.serviceName = serviceName;
        this.serviceDescription = serviceDescription;
        this.duration = duration;
        this.servicePrice = servicePrice;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
