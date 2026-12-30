package com.smartqueue.Smart_Queue.Service;

import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.AppointmentStatus;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Repository.AppointmentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TokenService {

    private final AppointmentRepo appointmentRepo;

    @Autowired
    public TokenService(AppointmentRepo appointmentRepo) {
        this.appointmentRepo = appointmentRepo;
    }

    //Get Tokens using appointment id

    public Appointment getTokenByAppointmentId(Long appointmentId) {
        //check appointment present or not  by id
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found "));

        if (appointment.getTokenNumber() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "TokenNumber Not Generate For this Appointment ");
        }
        return appointment;
    }

    //get All Waiting Tokens
    public List<Appointment> getWaitingToken() {
        return appointmentRepo.findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus.WAITING);
    }

    //update token status

    public Appointment updateTokenStatus(Long appointmentId, TokenStatus tokenStatus) {

        //appointment find by the id
        Appointment appointment = appointmentRepo.findById(appointmentId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment Not Found "));

        //check token generate or not

        if (appointment.getTokenNumber() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "TokenNumber Not Generate For this Appointment ");
        }

        //then now check token status

        TokenStatus currentTokenStatus = appointment.getTokenStatus();

        //validate the token transactions
        boolean validateTransaction = false;

        //check current status
        if (currentTokenStatus == TokenStatus.WAITING) {
            validateTransaction = tokenStatus == TokenStatus.CALLED || tokenStatus == TokenStatus.CANCELLED;
        } else if (currentTokenStatus == TokenStatus.CALLED) {
            validateTransaction = tokenStatus == TokenStatus.IN_PROGRESS || tokenStatus == TokenStatus.CANCELLED;
        } else if (currentTokenStatus == TokenStatus.IN_PROGRESS) {
            validateTransaction = tokenStatus == TokenStatus.COMPLETED;
        }
        if (!validateTransaction) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Token Status Transitions ");
        }

        //set
        appointment.setTokenStatus(tokenStatus);
        // Keep appointment status in sync when token is cancelled/completed
        if (tokenStatus == TokenStatus.CANCELLED) {
            appointment.setStatus(AppointmentStatus.CANCELED);
        } else if (tokenStatus == TokenStatus.COMPLETED) {
            appointment.setStatus(AppointmentStatus.COMPLETE);
        }

        return appointmentRepo.save(appointment);


    }

}
