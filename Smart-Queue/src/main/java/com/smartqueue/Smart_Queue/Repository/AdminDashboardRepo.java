package com.smartqueue.Smart_Queue.Repository;

import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface AdminDashboardRepo extends JpaRepository<Appointment, Long> {

    @Query(value = "SELECT COUNT(*) FROM users", nativeQuery = true)
    long countTotalUsers();

    @Query(value = "SELECT COUNT(*) FROM appointment", nativeQuery = true)
    long countTotalAppointments();

    @Query(value = "SELECT COUNT(*) FROM appointment WHERE appointment_date = :today",
            nativeQuery = true)
    long countTodayAppointments(@Param("today") LocalDate today);

    @Query(value = "SELECT COUNT(*) FROM services", nativeQuery = true)
    long countTotalServices();

    long countByTokenStatus(TokenStatus tokenStatus);

}
