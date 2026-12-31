package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.DTO.QueueResponse;
import com.smartqueue.Smart_Queue.DTO.WaitingTimeCalculationResponse;
import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Repository.AppointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class QueueService {
    private final AppointmentRepo appointmentRepo;

    @Autowired
    public QueueService(AppointmentRepo appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    //Get waiting queue
    public List<QueueResponse> getWaitingQueue() {
        //firstly get all the waiting queue in Ascending orders means fifo
        List<Appointment> appointments = appointmentRepo.findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus.WAITING);

        //response
        List<QueueResponse> queueResponses = new ArrayList<>();
        int position = 1;
        for (Appointment appointment : appointments) {
            queueResponses.add(convertToQueueResponses(appointment, position));
            position++;
        }
        return queueResponses;
    }

    //Get Next Token in fifo
    public QueueResponse getNextToken() {
        List<Appointment> appointments = appointmentRepo.findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus.WAITING);

        //check appointment empty or not
        //if yes
        if (appointments.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Waiting Token found");
        }

        return convertToQueueResponses(appointments.get(0), 1);

    }

    //get particular queue position
    public QueueResponse getQueuePosition(Long appointmentId) {

        List<Appointment> appointments = appointmentRepo.findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus.WAITING);
        //then iterate now

        for (int i = 0; i < appointments.size(); i++) {
            //get appointment
            Appointment appointment = appointments.get(i);
            //check
            if (appointment.getId().equals(appointmentId)) {
                return convertToQueueResponses(appointment, i + 1);
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found in the waiting queue");

    }

    // Convert Appointment entity into QueueResponse DTO
    private QueueResponse convertToQueueResponses(Appointment appointment, int position) {
        return new QueueResponse(
                appointment.getId(),
                appointment.getTokenNumber(),
                appointment.getUser().getName(),
                appointment.getServices().getServiceName(),
                appointment.getAppointmentDate(),
                appointment.getAppointmentTime(),
                position

        );
    }
}
