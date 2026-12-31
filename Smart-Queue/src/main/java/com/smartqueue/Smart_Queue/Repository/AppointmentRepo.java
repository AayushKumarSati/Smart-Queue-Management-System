package com.smartqueue.Smart_Queue.Repository;

import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.AppointmentStatus;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface AppointmentRepo extends JpaRepository<Appointment, Long> {

    boolean existsByServices_IdAndAppointmentDateAndAppointmentTimeAndStatus(Long serviceId, LocalDate appointmentDate, LocalTime appointmentTime, AppointmentStatus status);

    //    IdNot=means to avoid current appointment date and check all other dates
    boolean existsByServices_IdAndAppointmentDateAndAppointmentTimeAndStatusAndIdNot(
            Long serviceId,
            LocalDate appointmentDate,
            LocalTime appointmentTime,
            AppointmentStatus status,
            Long appointmentId
    );

    //find appointment using unique token

    Optional<Appointment> findByTokenNumber(String tokenNumber);

    //get all token with particular status
    //Queue management working like fifo because queue is works on the first in first out  principle
    //sort by ASc Order
    List<Appointment> findByTokenStatusOrderByAppointmentDateAscAppointmentTimeAsc(TokenStatus tokenStatus);

    //currently called and in progress appointment
    List<Appointment> findByTokenStatusIn(List<TokenStatus> tokenStatuses);

}
