package com.smartqueue.Smart_Queue.Controller;

import com.smartqueue.Smart_Queue.Entity.Appointment;
import com.smartqueue.Smart_Queue.Enums.TokenStatus;
import com.smartqueue.Smart_Queue.Service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tokens")
public class TokenController {

    private final TokenService tokenService;

    @Autowired
    public TokenController(TokenService tokenService) {
        this.tokenService = tokenService;
    }

    //Get Tokens by id
    @GetMapping("/{appointmentId}")
    public ResponseEntity<Appointment> getToken(@PathVariable Long appointmentId) {
        return ResponseEntity.ok(tokenService.getTokenByAppointmentId(appointmentId));
    }

    //get all waiting tokens
    @GetMapping("/waiting")
    public ResponseEntity<List<Appointment>> getWaitingTokens() {
        return ResponseEntity.ok(tokenService.getWaitingToken());
    }

    //update tokens status

    @PatchMapping("/{appointmentId}/status")
    public ResponseEntity<Appointment> updateStatus(@PathVariable Long appointmentId, @RequestParam TokenStatus tokenStatus) {
        return ResponseEntity.ok(tokenService.updateTokenStatus(appointmentId, tokenStatus));
    }


}
