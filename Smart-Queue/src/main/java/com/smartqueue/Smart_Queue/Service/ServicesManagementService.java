package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.ServiceStatusRequest;
import com.smartqueue.Smart_Queue.DTO.ServicesRequest;
import com.smartqueue.Smart_Queue.Entity.Services;
import com.smartqueue.Smart_Queue.Repository.ServicesRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ServicesManagementService {


    private final ServicesRepo servicesRepo;

    //Constructor Injections
    @Autowired
    public ServicesManagementService(ServicesRepo servicesRepo) {
        this.servicesRepo = servicesRepo;
    }

    //perform CRUD Operations for service management(C=Create)

    public Services createServices(ServicesRequest servicesRequest) {

        //if any services already exists or not
        if (servicesRepo.existsByServiceNameIgnoreCase(servicesRequest.getServiceName().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Service name already exists");
        }


        //otherwise create new services

        Services services = new Services();
        services.setServiceName(servicesRequest.getServiceName().trim());
        services.setServiceDescription(servicesRequest.getServiceDescription());
        services.setServicePrice(servicesRequest.getServicePrice());
        services.setDuration(servicesRequest.getDuration());
        services.setActive(true);

        System.out.println("Services created Successfully");

        return servicesRepo.save(services);


    }


    //Get all The Service By A (R=Read) as a list of service
    public List<Services> getAllServices() {
        return servicesRepo.findAll();
    }

    //Get Service By Service Id
    public Services getServicesById(Long id) {
        return servicesRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Services not Found by id " + id));
    }

    //update Service (U=Update) by id

    public Services updateServices(Long id, ServicesRequest servicesRequest) {
        Services exitingservices = getServicesById(id);

        //check services already exists or not if exists than update it otherwise we don't need to be updated
        if (!exitingservices.getServiceName().equalsIgnoreCase(servicesRequest.getServiceName().trim()) && servicesRepo.existsByServiceNameIgnoreCase(servicesRequest.getServiceName().trim())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Another service with this name already exists");
        }

        //update services if services is available on the db 
        exitingservices.setServiceName(servicesRequest.getServiceName().trim());
        exitingservices.setServiceDescription(servicesRequest.getServiceDescription());
        exitingservices.setDuration(servicesRequest.getDuration());
        exitingservices.setServicePrice(servicesRequest.getServicePrice());

        System.out.println("Services Updated  Successfully");
        //save it
        return servicesRepo.save(exitingservices);
    }

    //Activate or Deactivate The services
    public Services updateServicesStatus(Long id, ServiceStatusRequest serviceStatusRequest) {
        Services existingservices = getServicesById(id);
        existingservices.setActive(serviceStatusRequest.isActiveStatus());

        System.out.println("Services Activity Status updated Successfully");

        return servicesRepo.save(existingservices);
    }

    //Cancellation of the services (D=Delete)



}
