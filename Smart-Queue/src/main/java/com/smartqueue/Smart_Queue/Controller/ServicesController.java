package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.DTO.ServiceStatusRequest;
import com.smartqueue.Smart_Queue.DTO.ServicesRequest;
import com.smartqueue.Smart_Queue.Entity.Services;
import com.smartqueue.Smart_Queue.Service.ServicesManagementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
@RequestMapping("/api/services")
public class ServicesController {

    private ServicesManagementService serviceManagement;

    //Constructor Injections
    @Autowired
    public ServicesController(ServicesManagementService serviceManagement) {
        this.serviceManagement = serviceManagement;
    }

    //create service end points

    @PostMapping("/create")
    public ResponseEntity<ServicesManagementService> createServices(@Valid @RequestBody ServicesRequest servicesRequest) {
        Services services = serviceManagement.createServices(servicesRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(serviceManagement);
    }


    //get All Services
    @GetMapping("/allservices")
    public ResponseEntity<List<Services>> getAllServices() {
        return ResponseEntity.ok(serviceManagement.getAllServices());
    }

    //get services by id

    @GetMapping("/{id}")

    public ResponseEntity<Services> getById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceManagement.getServicesById(id));

    }

    //update services

    @PutMapping("/{id}")

    public ResponseEntity<Services> updateServices(@PathVariable Long id, @Valid @RequestBody ServicesRequest servicesRequest) {
        return ResponseEntity.ok(serviceManagement.updateServices(id, servicesRequest));
    }

    //update status EndPoints Activate/Deactivate

    @PostMapping("/{id}/status")
    public ResponseEntity<Services> updateServicesStataus(@PathVariable Long id, @Valid @RequestBody ServiceStatusRequest serviceStatusRequest) {
        return ResponseEntity.ok(serviceManagement.updateServicesStatus(id, serviceStatusRequest));
    }


}
