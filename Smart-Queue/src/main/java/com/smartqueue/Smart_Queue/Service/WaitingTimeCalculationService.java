package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.WaitingTimeCalculationResponse;
import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Repository.AppointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service

public class WaitingTimeCalculationService {
    private final AppointmentRepo appointmentRepo;

    @Autowired
    public WaitingTimeCalculationService(AppointmentRepo appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    public WaitingTimeCalculationResponse calculateWaitingTime(Long appointmentId) {
        // Get all waiting appointments in FIFO order
        List<Appointment> waitingAppointments = appointmentRepo.findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus.WAITING);
        // Find target appointment position
        int position = -1;
        Appointment targetAppointment = null;
        for (int i = 0; i < waitingAppointments.size(); i++) {
            if (waitingAppointments.get(i).getId().equals(appointmentId)) {
                position = i + 1;
                targetAppointment = waitingAppointments.get(i);
                break;

            }
        }

        //check target appointment null or not

        if (targetAppointment == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found in waiting Queue");
        }
        ;
        long waitingMinutes = 0;
        // Add currently called and in-progress service durations time
        List<Appointment> activeAppointments = appointmentRepo.findByTokenStatusIn(List.of(TokenStatus.CALLED, TokenStatus.IN_PROGRESS));

        for (Appointment appointment : activeAppointments) {
            waitingMinutes += appointment.getServices().getDuration();
        }

        //add service durations of employees ahead in queue
        for (int i = 0; i < position - 1; i++) {
            waitingMinutes += waitingAppointments.get(i).getServices().getDuration();
        }

        return new WaitingTimeCalculationResponse(targetAppointment.getId(),
                targetAppointment.getTokenNumber(),
                position, waitingMinutes, "MINUTES");
    }
}
