package com.smartqueue.Smart_Queue.Entity;

import com.smartqueue.Smart_Queue.Enums.AppointmentStatus;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "appointment")
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //i use manyToOne relationship for one user can book multiple appointments
    @ManyToOne(fetch = FetchType.LAZY)
    //in appointment table userid and serviceid works as a foreign key
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "services", nullable = false)
    private Services services;

    @Column(nullable = false)
    private LocalDate appointmentDate;

    @Column(nullable = false)
    private LocalTime appointmentTime;

    //@Enumerated(EnumType.STRING) is used to store status in db like booked etc
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    //UNIQUE TOKEN GENERATION AND STATUS MANAGEMENT
    //Unique Token Number
    @Column(unique = true)
    private String tokenNumber;

    //Current Token Status
    @Enumerated(EnumType.STRING)
    private TokenStatus tokenStatus;


    public Appointment() {
    }


    public Appointment(Long id, User user, Services services, LocalDate appointmentDate, LocalTime appointmentTime, AppointmentStatus status, String tokenNumber, TokenStatus tokenStatus) {
        this.id = id;
        this.user = user;
        this.services = services;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.status = status;
        this.tokenNumber = tokenNumber;
        this.tokenStatus = tokenStatus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Services getServices() {
        return services;
    }

    public void setServices(Services services) {
        this.services = services;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public LocalTime getAppointmentTime() {
        return appointmentTime;
    }

    public void setAppointmentTime(LocalTime appointmentTime) {
        this.appointmentTime = appointmentTime;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public String getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(String tokenNumber) {
        this.tokenNumber = tokenNumber;
    }

    public TokenStatus getTokenStatus() {
        return tokenStatus;
    }

    public void setTokenStatus(TokenStatus tokenStatus) {
        this.tokenStatus = tokenStatus;
    }
}
