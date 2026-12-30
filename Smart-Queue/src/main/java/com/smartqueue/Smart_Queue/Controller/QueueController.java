package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.DTO.QueueResponse;
import com.smartqueue.Smart_Queue.DTO.WaitingTimeCalculationResponse;
import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Service.QueueService;
import com.smartqueue.Smart_Queue.Service.WaitingTimeCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/queue")
public class QueueController {

    private final QueueService queueService;
    private final WaitingTimeCalculationService waitingTimeCalculationService;

    @Autowired

    public QueueController(QueueService queueService, WaitingTimeCalculationService waitingTimeCalculationService) {
        this.queueService = queueService;
        this.waitingTimeCalculationService = waitingTimeCalculationService;
    }

    //Get Complete waiting queue
    @GetMapping
    public ResponseEntity<List<QueueResponse>> getQueue() {
        return ResponseEntity.ok(queueService.getWaitingQueue());
    }

    //Get Next Token In Fifo Order
    @GetMapping("/next")
    public ResponseEntity<QueueResponse> getNextQueue() {
        return ResponseEntity.ok(queueService.getNextToken());
    }

    //get queue position in by appointment id
    @GetMapping("/position/{appointmentId}")
    public ResponseEntity<QueueResponse> getPosition(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(queueService.getQueuePosition(appointmentId));
    }

    // Calculate estimated waiting time
    @GetMapping("/waiting-time/{appointmentId}")
    public ResponseEntity<WaitingTimeCalculationResponse> getWaitingTime(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(waitingTimeCalculationService.calculateWaitingTime(appointmentId));
    }

}
