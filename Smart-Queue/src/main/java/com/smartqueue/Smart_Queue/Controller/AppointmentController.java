package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.DTO.AppointmentRequest;
import com.smartqueue.Smart_Queue.DTO.RescheduleRequest;
import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    @Autowired
    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    //crate

    @PostMapping("/booked")
    public ResponseEntity<Appointment> bookAppointment(@Valid @RequestBody AppointmentRequest appointmentRequest, Authentication authentication) {
        Appointment appointment = appointmentService.bookAppointment(appointmentRequest, authentication);
        return new ResponseEntity<>(appointment, HttpStatus.CREATED);

    }

    //get All Appointments

    @GetMapping("/showall")
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointement());
    }

    //get by id

    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getAppointmentById(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(appointmentService.getAppointmentById(id, authentication));
    }

    //Cancel the Appointment

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Appointment> cancelAppointment(@PathVariable Long id, Authentication authentication) {
        return ResponseEntity.ok(appointmentService.cacelAppointment(id, authentication));
    }

    //Reschedule Appointments
    @PutMapping("/{id}/reschedule")
    public ResponseEntity<Appointment> rescheduleAppointment(@PathVariable Long id, @Valid @RequestBody RescheduleRequest rescheduleRequest, Authentication authentication) {
        return ResponseEntity.ok(appointmentService.returnAppointment(id, rescheduleRequest, authentication));
    }

}
