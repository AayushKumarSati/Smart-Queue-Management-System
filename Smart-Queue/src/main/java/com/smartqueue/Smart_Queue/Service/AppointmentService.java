package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.AppointmentRequest;
import com.smartqueue.Smart_Queue.DTO.RescheduleRequest;
import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Entity.Services;
import com.smartqueue.Smart_Queue.Entity.User;
import com.smartqueue.Smart_Queue.Enums.AppointmentStatus;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Repository.AppointmentRepo;
import com.smartqueue.Smart_Queue.Repository.ServicesRepo;
import com.smartqueue.Smart_Queue.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AppointmentService {

    private final AppointmentRepo appointmentRepo;
    private final UserRepo userRepo;
    private final ServicesRepo servicesRepo;

    //Constructor Injections
    @Autowired

    public AppointmentService(AppointmentRepo appointmentRepo, UserRepo userRepo, ServicesRepo servicesRepo) {
        this.appointmentRepo = appointmentRepo;
        this.userRepo = userRepo;
        this.servicesRepo = servicesRepo;
    }

    //1:Book Appointment

    public Appointment bookAppointment(AppointmentRequest appointmentRequest, Authentication authentication) {
        //check user exists or not
        //User user = userRepo.findById(appointmentRequest.getUserId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));
        // Get logged-in user from JWT email

        User user = userRepo.findByEmail(authentication.getName()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User Not Found"));

        //check services exists or not

        Services services = servicesRepo.findById(appointmentRequest.getServiceId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Services Not Founds"));

        //check the services is actives or not
        if (!Boolean.TRUE.equals(services.getActive())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "This Services Currently unavailable !!");
        }

        //validate appointment

        validateAppointmentDateTime(
                appointmentRequest.getAppointmentDate(),
                appointmentRequest.getAppointmentTime());


        //Check the Slot is available or not
        boolean slotBooked = appointmentRepo.existsByServices_IdAndAppointmentDateAndAppointmentTimeAndStatus(services.getId(), appointmentRequest.getAppointmentDate(), appointmentRequest.getAppointmentTime(), AppointmentStatus.BOOKED);

        //if slot already booked than

        if (slotBooked) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This appointment slot is already booked");
        }

        //otherwise create appointment

        Appointment appointment = new Appointment();

        appointment.setUser(user);
        appointment.setServices(services);
        appointment.setAppointmentDate(appointmentRequest.getAppointmentDate());
        appointment.setAppointmentTime(appointmentRequest.getAppointmentTime());
        appointment.setStatus(AppointmentStatus.BOOKED);

        //Add token
        //starting token status
        appointment.setTokenStatus(TokenStatus.WAITING);

        //save appointment id
        Appointment savedAppointment = appointmentRepo.save(appointment);

        //Generate Unique Token using Appointment id
        String tokenNumber = String.format(
                "SQMS-%d-%04d", savedAppointment.getAppointmentDate().getYear(),
                savedAppointment.getId()
        );

        //set token
        savedAppointment.setTokenNumber(tokenNumber);


        System.out.println("The Appointment Booked Successfully!!");

//        return appointmentRepo.save(appointment);
        return appointmentRepo.save(savedAppointment);
    }


    //Get All The Appointment List of Appointment

    public List<Appointment> getAllAppointement() {
        return appointmentRepo.findAll();

    }

    //Get Appointment by id

    //public Appointment getAppointmentById(Long id) {
    //return appointmentRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found"));
    //    }
    //    By Using JWT
    public Appointment getAppointmentById(Long id, Authentication authentication) {
        Appointment appointment = appointmentRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found"));

        // ADMIN and STAFF can view any appointment
        if (hasRole(authentication, "ADMIN") ||
                hasRole(authentication, "STAFF")) {

            return appointment;


        }
        //or customer can view only their own appoinment
        checkAppointmentOwnership(appointment, authentication);
        return appointment;
    }

    //cancel Appointment

    public Appointment cacelAppointment(Long id, Authentication authentication) {


        Appointment appointment = appointmentRepo.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found "));

        //check appointment ownership
        checkAppointmentOwnership(appointment, authentication);

        //only booked apointment cancel
        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only booked appointments can be cancelled");
        }
        //otherise
        appointment.setStatus(AppointmentStatus.CANCELED);
        appointment.setTokenStatus(TokenStatus.CANCELLED);
        System.out.println("Appointment Cancelled Successfully !!");
        return appointmentRepo.save(appointment);


    }


    //Reschedule Appointment
    public Appointment returnAppointment(Long id, RescheduleRequest rescheduleRequest, Authentication authentication) {
        Appointment appointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Appointment Not Found"));

        //check ownership
        checkAppointmentOwnership(appointment, authentication);
        if (appointment.getStatus() != AppointmentStatus.BOOKED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Only booked appointments can be cancelled");
        }

        validateAppointmentDateTime(rescheduleRequest.getAppointmentDate(), rescheduleRequest.getAppointmentTime());

        boolean slotBooked = appointmentRepo.existsByServices_IdAndAppointmentDateAndAppointmentTimeAndStatusAndIdNot(appointment.getServices().getId(), rescheduleRequest.getAppointmentDate(), rescheduleRequest.getAppointmentTime(), AppointmentStatus.BOOKED, id);


        //if already booked new slot
        if (!slotBooked) {

            throw new ResponseStatusException(HttpStatus.CONFLICT, "New appointment slot is already booked");
        }
        appointment.setAppointmentTime(rescheduleRequest.getAppointmentTime());
        appointment.setAppointmentDate(rescheduleRequest.getAppointmentDate());

        return appointmentRepo.save(appointment);


    }


    //validate date and time means common date and time validations

    public void validateAppointmentDateTime(LocalDate localDate, LocalTime localTime) {
        //validate only present and future date for appointment
        // Check past date
        if (localDate.isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Appointment date cannot be in the past");
        }

        //check current date
        // Check today's time is not already passed
        if (localDate.isEqual(LocalDate.now()) && !localTime.isAfter(localTime.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Appointment time must be in the future ");

        }
    }


    // Check user role
    private boolean hasRole(Authentication authentication, String role) {

        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_" + role));
    }


    // Check appointment ownership
    private void checkAppointmentOwnership(
            Appointment appointment, Authentication authentication) {

        if (hasRole(authentication, "ADMIN")) {
            return;
        }

        if (!appointment.getUser().getEmail()
                .equalsIgnoreCase(authentication.getName())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You are not allowed to access this appointment");
        }
    }


}
